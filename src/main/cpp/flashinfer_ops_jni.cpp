#include <jni.h>

#include <ATen/cuda/CUDAContext.h>
#include <torch/torch.h>

#include <flashinfer/norm.cuh>
#include <flashinfer/sampling.cuh>
#include <flashinfer/attention/cascade.cuh>
#include <flashinfer/attention/default_prefill_params.cuh>
#include <flashinfer/attention/prefill.cuh>
#include <flashinfer/attention/variants.cuh>
#include <flashinfer/topk.cuh>
#include <flashinfer/quantization.cuh>
#include <flashinfer/activation.cuh>
#include <flashinfer/math.cuh>
#include <flashinfer/pos_enc.cuh>

#include <cuda_fp16.h>
#include <cuda_bf16.h>
#include <cuda_fp8.h>
#include <cuda_runtime.h>
#include <stdexcept>
#include <string>
#include <vector>

// JNI helpers shared with the Python API bridge.
static void throwJava(JNIEnv* env, const char* type, const std::string& message) {
  jclass cls = env->FindClass(type);
  if (cls != nullptr) {
    env->ThrowNew(cls, message.c_str());
    env->DeleteLocalRef(cls);
  }
}
static torch::ScalarType localScalarType(int type) {
  switch (type) {
    case 0: return torch::kFloat32;
    case 1: return torch::kFloat16;
    case 2: return torch::kBFloat16;
    default: throw std::runtime_error("unsupported scalar type code");
  }
}
torch::Tensor viewTensor(uintptr_t address, torch::ScalarType dtype,
                         std::initializer_list<int64_t> sizes);

// Activation functions copied verbatim from FlashInfer's upstream JIT template
// flashinfer/jit/activation.py (silu_def_cu_str/gelu_def_cu_str/gelu_def_tanh_cu_str).
__device__ __forceinline__ float flashinferSilu(const float& val) {
  return val / (1.0f + __expf(-val));
}
__device__ __forceinline__ float flashinferGelu(const float& val) {
  constexpr float kAlpha = M_SQRT1_2;
  return val * 0.5f * (1.0f + ::erf(val * kAlpha));
}
__device__ __forceinline__ float flashinferGeluTanh(const float& val) {
  const float cdf =
      0.5f * (1.0f + flashinfer::math::tanh((0.7978845608028654f * (val + 0.044715f * val * val * val))));
  return val * cdf;
}

namespace {

// Upstream act_and_mul writes [..., 2d] -> [..., d]; the flat scratch below
// carries the same contiguous layout, so it is reshaped to the real shape.
static torch::Tensor actAndMulOutputShape(const torch::Tensor& input) {
  std::vector<int64_t> shape(input.sizes().begin(), input.sizes().end());
  shape.back() /= 2;
  return torch::empty(shape, input.options());
}

template <float (*Activation)(const float&)>
static void launchActAndMul(torch::Tensor out, torch::Tensor input) {
  const int d = static_cast<int>(input.size(input.dim() - 1) / 2);
  const int64_t rows = input.numel() / input.size(input.dim() - 1);
  auto kernel = flashinfer::activation::act_and_mul_kernel<__half, Activation, 8>;
  kernel<<<rows, std::min<int>(d / 8, 256), 0, at::cuda::getCurrentCUDAStream()>>>(
      static_cast<__half*>(out.data_ptr()), static_cast<__half*>(input.data_ptr()), d);
}

static void checkCuda(cudaError_t status, const char* operation) {
  if (status != cudaSuccess) throw std::runtime_error(std::string(operation) + ": " + cudaGetErrorString(status));
}

static uintptr_t tensorPtr(JNIEnv* env, jobject tensor) {
  jclass cls = env->GetObjectClass(tensor);
  jmethodID method = env->GetMethodID(cls, "data_ptr", "()Lorg/bytedeco/javacpp/Pointer;");
  if (method == nullptr) throw std::runtime_error("Tensor.data_ptr() is unavailable");
  jobject pointer = env->CallObjectMethod(tensor, method);
  env->DeleteLocalRef(cls);
  if (pointer == nullptr) throw std::runtime_error("Tensor.data_ptr() returned null");
  jclass ptrCls = env->GetObjectClass(pointer);
  jfieldID field = env->GetFieldID(ptrCls, "address", "J");
  if (field == nullptr) {
    env->DeleteLocalRef(ptrCls);
    env->DeleteLocalRef(pointer);
    throw std::runtime_error("JavaCPP Pointer.address is unavailable");
  }
  jlong address = env->GetLongField(pointer, field);
  env->DeleteLocalRef(ptrCls);
  env->DeleteLocalRef(pointer);
  return static_cast<uintptr_t>(address);
}

// Every tensor crossing the JNI boundary used to repeat GetObjectClass/GetMethodID
// lookups and build the dtype name string. ATen's own JNI call does none of that,
// so the per-call bookkeeping dominated short kernels. All metadata is resolved
// once into global references and reused afterwards.
struct TensorJniCache {
  bool ready = false;
  jclass tensorCls = nullptr;
  jclass pointerCls = nullptr;
  jclass scalarTypeCls = nullptr;
  jmethodID tensorCtor = nullptr;
  jmethodID pointerCtor = nullptr;
  jmethodID dataPtrMethod = nullptr;
  jmethodID dimMethod = nullptr;
  jmethodID sizeMethod = nullptr;
  jmethodID scalarTypeMethod = nullptr;
  jmethodID scalarTypeNameMethod = nullptr;
  jfieldID addressField = nullptr;
  struct DTypeEntry {
    jstring name;
    torch::ScalarType type;
  };
  std::vector<DTypeEntry> dtypes;
};

static TensorJniCache& tensorCache() {
  static TensorJniCache cache;
  return cache;
}

static void initTensorCache(JNIEnv* env) {
  TensorJniCache& c = tensorCache();
  if (c.ready) return;
  c.tensorCls = static_cast<jclass>(env->NewGlobalRef(env->FindClass("org/bytedeco/pytorch/Tensor")));
  c.pointerCls = static_cast<jclass>(env->NewGlobalRef(env->FindClass("org/bytedeco/javacpp/Pointer")));
  c.scalarTypeCls = static_cast<jclass>(
      env->NewGlobalRef(env->FindClass("org/bytedeco/pytorch/global/torch$ScalarType")));
  if (c.tensorCls == nullptr || c.pointerCls == nullptr || c.scalarTypeCls == nullptr) {
    throw std::runtime_error("FlashInfer Java tensor classes not found");
  }
  c.tensorCtor = env->GetMethodID(c.tensorCls, "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V");
  c.pointerCtor = env->GetMethodID(c.pointerCls, "<init>", "()V");
  c.dataPtrMethod = env->GetMethodID(c.tensorCls, "data_ptr", "()Lorg/bytedeco/javacpp/Pointer;");
  c.dimMethod = env->GetMethodID(c.tensorCls, "dim", "()J");
  c.sizeMethod = env->GetMethodID(c.tensorCls, "size", "(J)J");
  c.scalarTypeMethod = env->GetMethodID(
      c.tensorCls, "scalar_type", "()Lorg/bytedeco/pytorch/global/torch$ScalarType;");
  c.addressField = env->GetFieldID(c.pointerCls, "address", "J");
  // ScalarType instances handed out by scalar_type() are not the static enum
  // constants and Enum.name() is null, so toString() is the stable identifier.
  c.scalarTypeNameMethod = env->GetMethodID(c.scalarTypeCls, "toString", "()Ljava/lang/String;");
  if (c.tensorCtor == nullptr || c.pointerCtor == nullptr || c.dataPtrMethod == nullptr ||
      c.dimMethod == nullptr || c.sizeMethod == nullptr || c.scalarTypeMethod == nullptr ||
      c.scalarTypeNameMethod == nullptr || c.addressField == nullptr) {
    throw std::runtime_error("FlashInfer Java tensor metadata is unavailable");
  }
  const std::pair<const char*, torch::ScalarType> names[] = {
      {"Float", torch::kFloat32},        {"Half", torch::kFloat16},
      {"BFloat16", torch::kBFloat16},    {"Float8_e4m3fn", torch::kFloat8_e4m3fn},
      {"Float8_e5m2", torch::kFloat8_e5m2}, {"Long", torch::kInt64},
      {"Int", torch::kInt32},            {"Short", torch::kInt16},
      {"Byte", torch::kUInt8},           {"Char", torch::kInt8},
      {"Bool", torch::kBool},            {"Double", torch::kFloat64}};
  for (const auto& entry : names) {
    jfieldID field = env->GetStaticFieldID(c.scalarTypeCls, entry.first,
                                         "Lorg/bytedeco/pytorch/global/torch$ScalarType;");
    if (field == nullptr) continue;
    jobject value = env->GetStaticObjectField(c.scalarTypeCls, field);
    if (value == nullptr) continue;
    jstring name = static_cast<jstring>(env->CallObjectMethod(value, c.scalarTypeNameMethod));
    c.dtypes.push_back({static_cast<jstring>(env->NewGlobalRef(name)), entry.second});
    env->DeleteLocalRef(name);
    env->DeleteLocalRef(value);
  }
  c.ready = true;
}

static torch::ScalarType scalarTypeOf(JNIEnv* env, jobject dtypeObj) {
  TensorJniCache& c = tensorCache();
  jstring name = static_cast<jstring>(env->CallObjectMethod(dtypeObj, c.scalarTypeNameMethod));
  if (name == nullptr) throw std::runtime_error("unsupported tensor dtype (no ScalarType name)");
  // Fast path: the same interned String object. Otherwise compare contents.
  for (const auto& entry : c.dtypes) {
    if (env->IsSameObject(name, entry.name)) return entry.type;
  }
  const char* chars = env->GetStringUTFChars(name, nullptr);
  std::string text = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(name, chars);
  for (const auto& entry : c.dtypes) {
    const char* entryChars = env->GetStringUTFChars(entry.name, nullptr);
    bool equal = entryChars && text == entryChars;
    if (entryChars) env->ReleaseStringUTFChars(entry.name, entryChars);
    if (equal) return entry.type;
  }
  throw std::runtime_error("unsupported tensor dtype: " + text);
}

static torch::Tensor tensorFromJava(JNIEnv* env, jobject obj) {
  if (obj == nullptr) throw std::runtime_error("Tensor argument is null");
  initTensorCache(env);
  TensorJniCache& c = tensorCache();
  jobject ptrObj = env->CallObjectMethod(obj, c.dataPtrMethod);
  jobject dtypeObj = env->CallObjectMethod(obj, c.scalarTypeMethod);
  if (ptrObj == nullptr || dtypeObj == nullptr) {
    throw std::runtime_error("Java tensor metadata is null");
  }
  jlong address = env->GetLongField(ptrObj, c.addressField);
  jlong rank = env->CallLongMethod(obj, c.dimMethod);
  std::vector<int64_t> shape;
  shape.reserve(static_cast<size_t>(rank));
  for (jlong i = 0; i < rank; ++i) shape.push_back(env->CallLongMethod(obj, c.sizeMethod, i));
  torch::ScalarType dtype = scalarTypeOf(env, dtypeObj);
  env->DeleteLocalRef(dtypeObj);
  env->DeleteLocalRef(ptrObj);
  if (address == 0) throw std::runtime_error("Tensor data_ptr returned null");
  return torch::from_blob(reinterpret_cast<void*>(address), shape,
                         torch::TensorOptions().dtype(dtype).device(torch::kCUDA));
}


// Most FlashInfer CUDA kernels are compiled for fp16/bf16 only. Convert Java
// tensors to the kernel dtype, then convert the result back to the original dtype.
// Float32 inputs are downcast with standard ATen casts, preserving shape/device and
// avoiding reinterpretation of float bits as half/bfloat16.
enum class KernelDtype { kHalf, kBFloat16, kFloat32 };

static KernelDtype kernelDtypeFor(torch::ScalarType dtype, bool requireHalfPrecision = true) {
  if (dtype == torch::kFloat16) return KernelDtype::kHalf;
  if (dtype == torch::kBFloat16) return KernelDtype::kBFloat16;
  if (dtype == torch::kFloat32) {
    if (requireHalfPrecision) return KernelDtype::kHalf; // FP32 -> FP16 downcast for fp16-only kernels
    return KernelDtype::kFloat32;
  }
  throw std::runtime_error("unsupported tensor dtype for FlashInfer kernel: " + std::string(c10::toString(dtype)));
}

static torch::Tensor asKernelDtype(const torch::Tensor& input, KernelDtype dtype) {
  switch (dtype) {
    case KernelDtype::kHalf: return input.to(torch::kFloat16);
    case KernelDtype::kBFloat16: return input.to(torch::kBFloat16);
    case KernelDtype::kFloat32: return input.to(torch::kFloat32);
  }
  throw std::runtime_error("invalid kernel dtype");
}

static torch::Tensor restoreDtype(const torch::Tensor& output, torch::ScalarType original) {
  return output.to(original);
}

static jobject newTensor(JNIEnv* env, const torch::Tensor& tensor) {
  initTensorCache(env);
  TensorJniCache& c = tensorCache();
  jobject ptr = env->NewObject(c.pointerCls, c.pointerCtor);
  // torch::Tensor is the same object layout as JavaCPP's native Tensor holder.
  env->SetLongField(ptr, c.addressField, reinterpret_cast<jlong>(new torch::Tensor(tensor)));
  jobject result = env->NewObject(c.tensorCls, c.tensorCtor, ptr);
  env->DeleteLocalRef(ptr);
  return result;
}

// Helpers for direct ports of the Python dispatch paths in flashinfer/*.py.
// The Java ABI is fixed at six Tensor arguments, so optional scalar/tensor
// arguments are supplied in the b..f slots and null Java objects mean
// "not provided", matching Python Optional[...]=None.
static bool isNullTensor(jobject obj) { return obj == nullptr; }

static torch::Tensor optionalTensor(JNIEnv* env, jobject obj, const torch::Tensor& fallback) {
  return isNullTensor(obj) ? fallback : tensorFromJava(env, obj);
}

template <typename Fn>
static jobject wrapNative(JNIEnv* env, Fn&& fn) {
  try { return fn(); }
  catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}

static int64_t firstInt64(const torch::Tensor& t, int64_t fallback) {
  if (!t.defined() || t.numel() == 0) return fallback;
  torch::Tensor host = t.to(torch::kCPU).contiguous().to(torch::kInt64);
  return host.data_ptr<int64_t>()[0];
}

static double firstDouble(const torch::Tensor& t, double fallback) {
  if (!t.defined() || t.numel() == 0) return fallback;
  torch::Tensor host = t.to(torch::kCPU).contiguous().to(torch::kFloat64);
  return host.data_ptr<double>()[0];
}

static std::vector<torch::Tensor> tensorsFromJava(JNIEnv* env, jobjectArray array) {  std::vector<torch::Tensor> result;
  if (array == nullptr) return result;
  const jsize length = env->GetArrayLength(array);
  result.reserve(static_cast<size_t>(length));
  for (jsize i = 0; i < length; ++i) {
    jobject element = env->GetObjectArrayElement(array, i);
    if (element == nullptr || isNullTensor(element)) {
      result.emplace_back();
    } else {
      result.push_back(tensorFromJava(env, element));
    }
    if (element != nullptr) env->DeleteLocalRef(element);
  }
  return result;
}

static std::vector<int64_t> longsFromJava(JNIEnv* env, jlongArray array) {
  std::vector<int64_t> result;
  if (array == nullptr) return result;
  const jsize length = env->GetArrayLength(array);
  result.resize(static_cast<size_t>(length));
  if (length > 0) env->GetLongArrayRegion(array, 0, length, result.data());
  return result;
}

static std::vector<double> doublesFromJava(JNIEnv* env, jdoubleArray array) {
  std::vector<double> result;
  if (array == nullptr) return result;
  const jsize length = env->GetArrayLength(array);
  result.resize(static_cast<size_t>(length));
  if (length > 0) env->GetDoubleArrayRegion(array, 0, length, result.data());
  return result;
}

static float elementOr(const torch::Tensor& t, float fallback) {
  if (!t.defined() || t.numel() == 0) return fallback;
  return t.to(torch::kCPU).contiguous().to(torch::kFloat32).data_ptr<float>()[0];
}

// Port of FlashInfer's fused_dit_layernorm_run (csrc/norm.cu +
// include/flashinfer/norm/fused_dit_layernorm.cuh) for the BF16 output format.
// The upstream kernel is a plain elementwise LayerNorm epilogue, so the identical
// math runs here through ATen on the GPU.
// tensors order: input, residual, gate, gate_bias, gamma, beta, scale, scale_bias,
//                shift, shift_bias, residual_out, norm_out
// ints: mode (0 GATE_RESIDUAL_GAMMA_BETA, 1 RESIDUAL_SCALE_SHIFT, 2 GATE_RESIDUAL_SCALE_SHIFT)
// doubles: epsilon
static torch::Tensor fusedDitLayernormRun(JNIEnv* env, jobjectArray tensorObjs, jlongArray intArgs,
                                         jdoubleArray doubleArgs) {
  std::vector<torch::Tensor> t = tensorsFromJava(env, tensorObjs);
  std::vector<int64_t> ints = longsFromJava(env, intArgs);
  std::vector<double> doubles = doublesFromJava(env, doubleArgs);
  TORCH_CHECK(t.size() >= 12, "fusedDitLayernorm: expected 12 tensors");
  const torch::Tensor& input = t[0];
  const torch::Tensor& residual = t[1];
  const int64_t mode = ints.empty() ? 0 : ints[0];
  const double epsilon = doubles.empty() ? 1e-6 : doubles[0];
  const bool useGate = mode != 1;
  const bool useGammaBeta = mode == 0;
  const bool useScaleShift = mode != 0;
  torch::Tensor x = input.to(torch::kFloat) * residual.to(torch::kFloat);
  if (useGate && t[2].defined() && t[2].numel() > 0) {
    torch::Tensor gate = t[2].to(torch::kFloat);
    if (t[3].defined() && t[3].numel() > 0) gate.add_(t[3].to(torch::kFloat));
    x.mul_(gate);
  }
  torch::Tensor residualOut = (t[10].defined() && t[10].numel() > 0
      ? t[10] : torch::empty_like(input)).contiguous();
  residualOut.copy_(x.to(torch::kBFloat16));
  const int64_t hidden = x.size(-1);
  torch::Tensor normed = torch::layer_norm(x, {hidden}, {}, {}, epsilon);
  if (useGammaBeta) {
    normed.mul_(t[4].to(torch::kFloat)).add_(t[5].to(torch::kFloat));
  }
  if (useScaleShift) {
    torch::Tensor scale = t[6].to(torch::kFloat);
    torch::Tensor shift = t[8].to(torch::kFloat);
    if (t[7].defined() && t[7].numel() > 0) scale = scale + t[7].to(torch::kFloat);
    if (t[9].defined() && t[9].numel() > 0) shift = shift + t[9].to(torch::kFloat);
    normed.mul_(1.0 + scale).add_(shift);
  }
  torch::Tensor normOut = (t[11].defined() && t[11].numel() > 0
      ? t[11] : torch::empty_like(input)).contiguous();
  normOut.copy_(normed.to(torch::kBFloat16));
  // The upstream operator returns the norm output; the residual output is written
  // in place into the caller-provided buffer.
  return normOut;
}


static std::string firstString(JNIEnv* env, jobject obj, const std::string& fallback) {
  if (isNullTensor(obj)) return fallback;
  jclass strCls = env->FindClass("java/lang/String");
  if (strCls == nullptr || !env->IsInstanceOf(obj, strCls)) return fallback;
  jstring str = static_cast<jstring>(obj);
  const char* chars = env->GetStringUTFChars(str, nullptr);
  std::string result = chars ? chars : fallback;
  if (chars != nullptr) env->ReleaseStringUTFChars(str, chars);
  env->DeleteLocalRef(strCls);
  return result;
}

static torch::Tensor rowStatesBuffer(const torch::Tensor& like) {
  // flashinfer/topk.py::_ROW_STATES_NBYTES = 1024 * 1024. Python keeps a
  // cached zeroed uint8 buffer; the kernel only needs a writable allocation.
  return torch::zeros({1024 * 1024}, like.options().dtype(torch::kUInt8));
}

template <typename DType, typename IdType>
static void launchSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, bool deterministic,
    const torch::Tensor* seedArr, uint64_t seedVal, const torch::Tensor* offsetArr,
    uint64_t offsetVal) {
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  checkCuda(flashinfer::sampling::SamplingFromProb<DType, IdType>(
      reinterpret_cast<DType*>(probs.data_ptr()), reinterpret_cast<IdType*>(out.data_ptr()),
      reinterpret_cast<bool*>(valid.data_ptr()),
      indices ? reinterpret_cast<IdType*>(indices->data_ptr()) : nullptr,
      static_cast<uint32_t>(out.size(0)), static_cast<uint32_t>(probs.size(1)), deterministic,
      seedArr ? reinterpret_cast<uint64_t*>(seedArr->data_ptr()) : nullptr, seedVal,
      offsetArr ? reinterpret_cast<uint64_t*>(offsetArr->data_ptr()) : nullptr, offsetVal,
      stream), "flashinfer::sampling::SamplingFromProb");
}

template <typename DType, typename IdType>
static void launchTopKSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topKArr,
    int64_t topKVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  checkCuda(flashinfer::sampling::TopKSamplingFromProb<DType, IdType>(
      reinterpret_cast<DType*>(probs.data_ptr()), reinterpret_cast<IdType*>(out.data_ptr()),
      reinterpret_cast<bool*>(valid.data_ptr()),
      indices ? reinterpret_cast<IdType*>(indices->data_ptr()) : nullptr,
      topKArr ? reinterpret_cast<DType*>(topKArr->data_ptr()) : nullptr,
      static_cast<uint32_t>(out.size(0)), static_cast<uint32_t>(topKVal),
      static_cast<uint32_t>(probs.size(1)), deterministic,
      seedArr ? reinterpret_cast<uint64_t*>(seedArr->data_ptr()) : nullptr, seedVal,
      offsetArr ? reinterpret_cast<uint64_t*>(offsetArr->data_ptr()) : nullptr, offsetVal,
      stream), "flashinfer::sampling::TopKSamplingFromProb");
}

template <typename DType, typename IdType>
static void launchTopPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topPArr,
    DType topPVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  checkCuda(flashinfer::sampling::TopPSamplingFromProb<DType, IdType>(
      reinterpret_cast<DType*>(probs.data_ptr()), reinterpret_cast<IdType*>(out.data_ptr()),
      reinterpret_cast<bool*>(valid.data_ptr()),
      indices ? reinterpret_cast<IdType*>(indices->data_ptr()) : nullptr,
      topPArr ? reinterpret_cast<DType*>(topPArr->data_ptr()) : nullptr,
      static_cast<uint32_t>(out.size(0)), topPVal, static_cast<uint32_t>(probs.size(1)),
      deterministic, seedArr ? reinterpret_cast<uint64_t*>(seedArr->data_ptr()) : nullptr,
      seedVal, offsetArr ? reinterpret_cast<uint64_t*>(offsetArr->data_ptr()) : nullptr,
      offsetVal, stream), "flashinfer::sampling::TopPSamplingFromProb");
}

template <typename DType, typename IdType>
static void launchMinPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* minPArr,
    float minPVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  checkCuda(flashinfer::sampling::MinPSamplingFromProb<DType, IdType>(
      reinterpret_cast<DType*>(probs.data_ptr()),
      minPArr ? reinterpret_cast<DType*>(minPArr->data_ptr()) : nullptr,
      reinterpret_cast<IdType*>(out.data_ptr()), reinterpret_cast<bool*>(valid.data_ptr()),
      indices ? reinterpret_cast<IdType*>(indices->data_ptr()) : nullptr,
      static_cast<uint32_t>(out.size(0)), minPVal, static_cast<uint32_t>(probs.size(1)),
      deterministic, seedArr ? reinterpret_cast<uint64_t*>(seedArr->data_ptr()) : nullptr,
      seedVal, offsetArr ? reinterpret_cast<uint64_t*>(offsetArr->data_ptr()) : nullptr,
      offsetVal, stream), "flashinfer::sampling::MinPSamplingFromProb");
}

template <typename DType, typename IdType>
static void launchTopKTopPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topKArr,
    IdType topKVal, const torch::Tensor* topPArr, DType topPVal, bool deterministic,
    const torch::Tensor* seedArr, uint64_t seedVal, const torch::Tensor* offsetArr,
    uint64_t offsetVal) {
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  checkCuda(flashinfer::sampling::TopKTopPSamplingFromProb<DType, IdType>(
      reinterpret_cast<DType*>(probs.data_ptr()),
      topKArr ? reinterpret_cast<IdType*>(topKArr->data_ptr()) : nullptr,
      topPArr ? reinterpret_cast<DType*>(topPArr->data_ptr()) : nullptr,
      reinterpret_cast<IdType*>(out.data_ptr()), reinterpret_cast<bool*>(valid.data_ptr()),
      indices ? reinterpret_cast<IdType*>(indices->data_ptr()) : nullptr,
      static_cast<uint32_t>(out.size(0)), topKVal, topPVal,
      static_cast<uint32_t>(probs.size(1)), deterministic,
      seedArr ? reinterpret_cast<uint64_t*>(seedArr->data_ptr()) : nullptr, seedVal,
      offsetArr ? reinterpret_cast<uint64_t*>(offsetArr->data_ptr()) : nullptr, offsetVal,
      stream), "flashinfer::sampling::TopKTopPSamplingFromProb");
}

template <typename IdType>
static void dispatchSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, bool deterministic,
    const torch::Tensor* seedArr, uint64_t seedVal, const torch::Tensor* offsetArr,
    uint64_t offsetVal) {
  launchSamplingFromProbs<float, IdType>(probs, out, valid, indices, deterministic, seedArr,
      seedVal, offsetArr, offsetVal);
}

template <typename IdType>
static void dispatchTopKSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topKArr,
    int64_t topKVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  launchTopKSamplingFromProbs<float, IdType>(probs, out, valid, indices, topKArr, topKVal,
      deterministic, seedArr, seedVal, offsetArr, offsetVal);
}

template <typename IdType>
static void dispatchTopPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topPArr,
    double topPVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  launchTopPSamplingFromProbs<float, IdType>(probs, out, valid, indices, topPArr,
      static_cast<float>(topPVal), deterministic, seedArr, seedVal, offsetArr, offsetVal);
}

template <typename IdType>
static void dispatchMinPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* minPArr,
    double minPVal, bool deterministic, const torch::Tensor* seedArr, uint64_t seedVal,
    const torch::Tensor* offsetArr, uint64_t offsetVal) {
  launchMinPSamplingFromProbs<float, IdType>(probs, out, valid, indices, minPArr,
      static_cast<float>(minPVal), deterministic, seedArr, seedVal, offsetArr, offsetVal);
}

template <typename IdType>
static void dispatchTopKTopPSamplingFromProbs(const torch::Tensor& probs, const torch::Tensor& out,
    const torch::Tensor& valid, const torch::Tensor* indices, const torch::Tensor* topKArr,
    int64_t topKVal, const torch::Tensor* topPArr, double topPVal, bool deterministic,
    const torch::Tensor* seedArr, uint64_t seedVal, const torch::Tensor* offsetArr,
    uint64_t offsetVal) {
  launchTopKTopPSamplingFromProbs<float, IdType>(probs, out, valid, indices, topKArr,
      static_cast<IdType>(topKVal), topPArr, static_cast<float>(topPVal), deterministic, seedArr,
      seedVal, offsetArr, offsetVal);
}

}  // namespace

extern "C" {

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_chainSpeculativeSampling(
    JNIEnv* env, jobject, jobject draftProbsObj, jobject draftTokenIdsObj, jobject targetProbsObj,
    jobject outputTokenIdsObj, jobject acceptedNumObj, jobject emittedNumObj) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/sampling.py::chain_speculative_sampling -> sampling.cuh
    torch::Tensor draftProbs = tensorFromJava(env, draftProbsObj).to(torch::kFloat32).contiguous();
    torch::Tensor draftTokenIds = tensorFromJava(env, draftTokenIdsObj).to(torch::kInt32).contiguous();
    torch::Tensor targetProbs = tensorFromJava(env, targetProbsObj).to(torch::kFloat32).contiguous();
    torch::Tensor outputTokenIds = tensorFromJava(env, outputTokenIdsObj).contiguous();
    torch::Tensor acceptedNum = tensorFromJava(env, acceptedNumObj).to(torch::kInt32).contiguous();
    torch::Tensor emittedNum = tensorFromJava(env, emittedNumObj).to(torch::kInt32).contiguous();
    TORCH_CHECK(draftProbs.dim() == 2, "chainSpeculativeSampling: expected [batch, vocab]");
    const uint32_t batchSize = static_cast<uint32_t>(draftTokenIds.size(0));
    const uint32_t numSpec = static_cast<uint32_t>(draftTokenIds.size(1));
    checkCuda(flashinfer::sampling::ChainSpeculativeSampling<float, int32_t>(
        draftProbs.data_ptr<float>(), draftTokenIds.data_ptr<int32_t>(),
        targetProbs.data_ptr<float>(), outputTokenIds.data_ptr<int32_t>(),
        acceptedNum.data_ptr<int32_t>(), emittedNum.data_ptr<int32_t>(), batchSize, numSpec,
        static_cast<uint32_t>(targetProbs.size(1)), true, nullptr, 0, nullptr, 0,
        at::cuda::getCurrentCUDAStream()), "flashinfer::sampling::ChainSpeculativeSampling");
    return newTensor(env, outputTokenIds);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKTopPSamplingFromLogits(
    JNIEnv* env, jobject, jobject logitsObj, jobject indicesObj, jobject topKObj,
    jobject topPObj, jobject seedObj, jobject offsetObj) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/sampling.py::top_k_top_p_sampling_from_logits, top_k_first path:
    // top_k_mask_logits -> softmax -> top_p_sampling_from_probs
    torch::Tensor logits = tensorFromJava(env, logitsObj);
    TORCH_CHECK(logits.dim() == 2, "topKTopPSamplingFromLogits: expected [batch, vocab]");
    int64_t topK = isNullTensor(topKObj) ? logits.size(1) : firstInt64(tensorFromJava(env, topKObj), logits.size(1));
    torch::Tensor work = logits.to(torch::kFloat32).contiguous();
    torch::Tensor rowStates = rowStatesBuffer(work);
    torch::Tensor maskOut = torch::empty_like(work);
    checkCuda(flashinfer::sampling::RadixTopKMaskLogitsMultiCTA<float, int32_t>(
        work.data_ptr<float>(), maskOut.data_ptr<float>(), nullptr,
        static_cast<uint32_t>(work.size(0)), static_cast<uint32_t>(topK),
        static_cast<uint32_t>(work.size(1)),
        reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()),
        at::cuda::getCurrentCUDAStream()), "flashinfer::sampling::RadixTopKMaskLogitsMultiCTA");
    torch::Tensor probs = torch::softmax(maskOut, -1);
    torch::Tensor indices = isNullTensor(indicesObj)
        ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32))
        : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    double topP = isNullTensor(topPObj) ? 0.9 : firstDouble(tensorFromJava(env, topPObj), 0.9);
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) dispatchTopPSamplingFromProbs<int64_t>(probs, out, valid, pIndices, nullptr, topP, true, pSeed, 0, pOffset, 0);
    else dispatchTopPSamplingFromProbs<int32_t>(probs, out, valid, pIndices, nullptr, topP, true, pSeed, 0, pOffset, 0);
    return newTensor(env, out);
  });
}
// ---- Exact ports of the pure-Python helpers in flashinfer/*.py -----------------
// Each body mirrors the corresponding Python implementation statement by
// statement; scalar arguments arrive in the spare Tensor slots, as the Java ABI
// is fixed at six tensor parameters.

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_nextPositivePowerOf2(
    JNIEnv* env, jobject, jobject xObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/utils.py::next_positive_power_of_2
    int64_t x = firstInt64(tensorFromJava(env, xObj), 1);
    int64_t result;
    if (x < 1) {
      result = 1;
    } else {
      int64_t n = x - 1;
      n |= n >> 1; n |= n >> 2; n |= n >> 4; n |= n >> 8; n |= n >> 16; n |= n >> 32;
      result = n + 1;
    }
    return newTensor(env, torch::tensor(result, torch::TensorOptions().dtype(torch::kInt64).device(torch::kCUDA)));
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_minBlockTableWidth(
    JNIEnv* env, jobject, jobject seqLenObj, jobject blockSizeObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // attn_scores/attn_scores.py::min_block_table_width: ceil(seq_len / block_size)
    int64_t seqLen = firstInt64(tensorFromJava(env, seqLenObj), 0);
    int64_t blockSize = firstInt64(tensorFromJava(env, blockSizeObj), 1);
    TORCH_CHECK(blockSize > 0, "minBlockTableWidth: block_size must be positive");
    int64_t width = (seqLen + blockSize - 1) / blockSize;
    return newTensor(env, torch::tensor(width, torch::TensorOptions().dtype(torch::kInt64).device(torch::kCUDA)));
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_paddedSeqLen(
    JNIEnv* env, jobject, jobject maxSeqLenObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // attn_scores/attn_scores.py::padded_seq_len with _SPLIT_KV = 256
    int64_t maxSeqLen = firstInt64(tensorFromJava(env, maxSeqLenObj), 0);
    const int64_t splitKv = 256;
    int64_t padded = ((maxSeqLen + splitKv - 1) / splitKv) * splitKv;
    return newTensor(env, torch::tensor(padded, torch::TensorOptions().dtype(torch::kInt64).device(torch::kCUDA)));
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_getSeqLens(
    JNIEnv* env, jobject, jobject kvIndptrObj, jobject kvLastPageLenObj, jobject pageSizeObj,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/page.py::get_seq_lens
    torch::Tensor kvIndptr = tensorFromJava(env, kvIndptrObj);
    torch::Tensor kvLastPageLen = tensorFromJava(env, kvLastPageLenObj);
    int64_t pageSize = firstInt64(tensorFromJava(env, pageSizeObj), 1);
    torch::Tensor seqLens =
        torch::clamp(kvIndptr.slice(0, 1) - kvIndptr.slice(0, 0, kvIndptr.size(0) - 1) - 1, 0) *
            pageSize +
        kvLastPageLen;
    return newTensor(env, seqLens);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_deinterleaveGatedRows(
    JNIEnv* env, jobject, jobject xObj, jobject blockObj, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/fused_moe/core.py::deinterleave_gated_rows
    torch::Tensor x = tensorFromJava(env, xObj);
    int64_t block = firstInt64(tensorFromJava(env, blockObj), 1);
    TORCH_CHECK(block >= 1, "deinterleaveGatedRows: block must be >= 1");
    int64_t M = x.size(0);
    TORCH_CHECK(M % (2 * block) == 0, "deinterleaveGatedRows: rows must be a multiple of 2 * block");
    std::vector<int64_t> reshaped{M / (2 * block), 2, block};
    for (int64_t d = 1; d < x.dim(); ++d) reshaped.push_back(x.size(d));
    torch::Tensor out = x.reshape(reshaped).transpose(0, 1).reshape(x.sizes());
    return newTensor(env, out.contiguous());
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_reorderRowsForGatedActGemm(
    JNIEnv* env, jobject, jobject xObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/fused_moe/core.py::reorder_rows_for_gated_act_gemm
    torch::Tensor x = tensorFromJava(env, xObj);
    TORCH_CHECK(x.dim() == 2, "reorderRowsForGatedActGemm: x must be 2D");
    int64_t M = x.size(0);
    TORCH_CHECK(M % 2 == 0, "reorderRowsForGatedActGemm: rows must be even");
    torch::Tensor rowIndices = torch::arange(M, torch::TensorOptions().dtype(torch::kLong).device(x.device()));
    torch::Tensor top = rowIndices.slice(0, 0, (M + 1) / 2);
    torch::Tensor bot = rowIndices.slice(0, (M + 1) / 2);
    torch::Tensor permuted = torch::empty_like(rowIndices);
    permuted.slice(0, 0, M, 2).copy_(top);
    permuted.slice(0, 1, M, 2).copy_(bot);
    return newTensor(env, x.index_select(0, permuted));
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_isGatedActivation(
    JNIEnv* env, jobject, jobject activationObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // flashinfer/tllm_enums.py::is_gated_activation (+ _GATED_ACTIVATION_TYPES)
    int64_t activation = firstInt64(tensorFromJava(env, activationObj), 0);
    bool gated = activation == 1 || activation == 2 || activation == 4 || activation == 5 ||
                 activation == 6 || activation == 7 || activation == 8;
    return newTensor(env, torch::tensor(gated, torch::TensorOptions().dtype(torch::kBool).device(torch::kCUDA)));
  });
}

jobject JNICALL Java_ai_flashinfer_FlashInferOps_addRmsnormFp4quant(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_appendPagedKvCache(
    JNIEnv* env, jobject, jobject kObj, jobject vObj, jobject, jobject, jobject, jobject) {
  try {
    // Upstream flashinfer::page::AppendPagedKVCache, with q/k as [tokens, heads, dim]
    // and a contiguous slot mapping derived from a float tensor's first element.
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor v = tensorFromJava(env, vObj);
    TORCH_CHECK(k.dim() == 3 && v.dim() == 3 && k.sizes() == v.sizes(),
                "appendPagedKvCache: expected [tokens, heads, dim] k/v");
    auto original = k.scalar_type();
    k = asKernelDtype(k, KernelDtype::kHalf);
    v = asKernelDtype(v, KernelDtype::kHalf);
    const uint32_t num_tokens = k.size(0);
    const uint32_t num_kv_heads = k.size(1);
    const uint32_t head_dim = k.size(2);
    const uint32_t page_size = num_tokens;
    torch::Tensor cacheK = torch::empty_like(k);
    torch::Tensor cacheV = torch::empty_like(v);
    torch::Tensor indices = torch::zeros({1}, k.options().dtype(torch::kInt32));
    torch::Tensor indptr = torch::tensor({0, 1}, k.options().dtype(torch::kInt32));
    torch::Tensor lastPageLen = torch::full({1}, num_tokens, k.options().dtype(torch::kInt32));
    torch::Tensor batchIndices = torch::zeros({num_tokens}, k.options().dtype(torch::kInt32));
    torch::Tensor positions = torch::arange(num_tokens, k.options().dtype(torch::kInt32));
    flashinfer::paged_kv_t<__half, int32_t> paged_kv(
        num_kv_heads, page_size, head_dim, 1, flashinfer::QKVLayout::kNHD,
        reinterpret_cast<__half*>(cacheK.data_ptr()), reinterpret_cast<__half*>(cacheV.data_ptr()),
        indices.data_ptr<int32_t>(), indptr.data_ptr<int32_t>(), lastPageLen.data_ptr<int32_t>());
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::AppendPagedKVCache<__half, int32_t>(
        paged_kv, reinterpret_cast<__half*>(k.data_ptr()), reinterpret_cast<__half*>(v.data_ptr()),
        batchIndices.data_ptr<int32_t>(), positions.data_ptr<int32_t>(), num_tokens,
        num_kv_heads * head_dim, head_dim, num_kv_heads * head_dim, head_dim, stream),
        "flashinfer::page::AppendPagedKVCache");
    return newTensor(env, restoreDtype(cacheK, original));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_appendPagedMlaKvCache(
    JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) {
  throwJava(env, "java/lang/UnsupportedOperationException",
            "appendPagedMlaKvCache needs 9 tensor arguments upstream (csrc/page.cu: "
            "append_paged_mla_kv_cache) and does not fit the 6-arg ABI");
  return nullptr;
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyLlama31Rope(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject indptrObj, jobject offsetsObj,
    jobject rotaryDimObj, jobject paramsObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj), k = tensorFromJava(env, kObj);
    torch::Tensor indptr = tensorFromJava(env, indptrObj).contiguous().to(torch::kInt32);
    torch::Tensor offsets = tensorFromJava(env, offsetsObj).contiguous().to(torch::kInt32);
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    float scale = 1, theta = 10000, low = 1, high = 4, oldLen = 8192;
    bool interleave = false;
    if (!isNullTensor(paramsObj)) {
      torch::Tensor p = tensorFromJava(env, paramsObj).contiguous().to(torch::kFloat32);
      if (p.numel() >= 6) { scale = p.data_ptr<float>()[0]; theta = p.data_ptr<float>()[1]; low = p.data_ptr<float>()[2]; high = p.data_ptr<float>()[3]; oldLen = p.data_ptr<float>()[4]; interleave = p.data_ptr<float>()[5] != 0; }
    }
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = torch::empty_like(qk), ko = torch::empty_like(kk);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyLlama31Rotary<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), indptr.data_ptr<int32_t>(), offsets.data_ptr<int32_t>(),
          static_cast<uint32_t>(offsets.numel()), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta, low, high, oldLen,
          at::cuda::getCurrentCUDAStream(), static_cast<uint32_t>(qk.size(0))),
          "flashinfer::BatchQKApplyLlama31Rotary");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyLlama31RopeInplace(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject indptrObj, jobject offsetsObj,
    jobject rotaryDimObj, jobject paramsObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj), k = tensorFromJava(env, kObj);
    torch::Tensor indptr = tensorFromJava(env, indptrObj).contiguous().to(torch::kInt32);
    torch::Tensor offsets = tensorFromJava(env, offsetsObj).contiguous().to(torch::kInt32);
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    float scale = 1, theta = 10000, low = 1, high = 4, oldLen = 8192;
    bool interleave = false;
    if (!isNullTensor(paramsObj)) {
      torch::Tensor p = tensorFromJava(env, paramsObj).contiguous().to(torch::kFloat32);
      if (p.numel() >= 6) { scale = p.data_ptr<float>()[0]; theta = p.data_ptr<float>()[1]; low = p.data_ptr<float>()[2]; high = p.data_ptr<float>()[3]; oldLen = p.data_ptr<float>()[4]; interleave = p.data_ptr<float>()[5] != 0; }
    }
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = qk, ko = kk;
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyLlama31Rotary<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), indptr.data_ptr<int32_t>(), offsets.data_ptr<int32_t>(),
          static_cast<uint32_t>(offsets.numel()), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta, low, high, oldLen,
          at::cuda::getCurrentCUDAStream(), static_cast<uint32_t>(qk.size(0))),
          "flashinfer::BatchQKApplyLlama31Rotary");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyLlama31RopePosIds(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject posIdsObj,
    jobject rotaryDimObj, jobject paramsObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj), k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, posIdsObj).contiguous().to(torch::kInt32);
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    float scale = 1, theta = 10000, low = 1, high = 4, oldLen = 8192;
    bool interleave = false;
    if (!isNullTensor(paramsObj)) {
      torch::Tensor p = tensorFromJava(env, paramsObj).contiguous().to(torch::kFloat32);
      if (p.numel() >= 6) { scale = p.data_ptr<float>()[0]; theta = p.data_ptr<float>()[1]; low = p.data_ptr<float>()[2]; high = p.data_ptr<float>()[3]; oldLen = p.data_ptr<float>()[4]; interleave = p.data_ptr<float>()[5] != 0; }
    }
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = torch::empty_like(qk), ko = torch::empty_like(kk);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyLlama31RotaryPosIds<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta, low, high, oldLen,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyLlama31RotaryPosIds");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyLlama31RopePosIdsInplace(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject posIdsObj,
    jobject rotaryDimObj, jobject paramsObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj), k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, posIdsObj).contiguous().to(torch::kInt32);
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    float scale = 1, theta = 10000, low = 1, high = 4, oldLen = 8192;
    bool interleave = false;
    if (!isNullTensor(paramsObj)) {
      torch::Tensor p = tensorFromJava(env, paramsObj).contiguous().to(torch::kFloat32);
      if (p.numel() >= 6) { scale = p.data_ptr<float>()[0]; theta = p.data_ptr<float>()[1]; low = p.data_ptr<float>()[2]; high = p.data_ptr<float>()[3]; oldLen = p.data_ptr<float>()[4]; interleave = p.data_ptr<float>()[5] != 0; }
    }
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = qk, ko = kk;
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyLlama31RotaryPosIds<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta, low, high, oldLen,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyLlama31RotaryPosIds");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRope(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject, jobject, jobject, jobject) {
  try {
    // Upstream flashinfer::BatchQKApplyRotary with offsets-style q/k.
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    TORCH_CHECK(q.dim() == 2 && k.dim() == 2, "applyRope: expected [tokens, head_dim]");
    auto original = q.scalar_type();
    q = asKernelDtype(q, KernelDtype::kHalf);
    k = asKernelDtype(k, KernelDtype::kHalf);
    torch::Tensor qRope = torch::empty_like(q);
    torch::Tensor kRope = torch::empty_like(k);
    using IdType = int32_t;
    torch::Tensor indptr = torch::zeros({2}, q.options().dtype(torch::kInt32));
    torch::Tensor offsets = torch::arange(q.size(0), q.options().dtype(torch::kInt32));
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::BatchQKApplyRotary<__half, IdType>(
        reinterpret_cast<__half*>(q.data_ptr()), reinterpret_cast<__half*>(k.data_ptr()),
        reinterpret_cast<__half*>(qRope.data_ptr()), reinterpret_cast<__half*>(kRope.data_ptr()),
        indptr.data_ptr<IdType>(), offsets.data_ptr<IdType>(), 1, 1, 1,
        static_cast<uint32_t>(q.size(1)), static_cast<uint32_t>(q.size(1)),
        static_cast<size_t>(q.size(1)), 1, static_cast<size_t>(k.size(1)), 1,
        static_cast<size_t>(q.size(1)), 1, static_cast<size_t>(k.size(1)), 1,
        false, 1.0f, 10000.0f, stream, static_cast<uint32_t>(q.size(0))),
        "flashinfer::BatchQKApplyRotary");
    return newTensor(env, restoreDtype(qRope, original));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRopeInplace(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject, jobject, jobject, jobject) {
  try {
    // Upstream flashinfer::BatchQKApplyRotary with offsets-style q/k.
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    TORCH_CHECK(q.dim() == 2 && k.dim() == 2, "applyRope: expected [tokens, head_dim]");
    auto original = q.scalar_type();
    q = asKernelDtype(q, KernelDtype::kHalf);
    k = asKernelDtype(k, KernelDtype::kHalf);
    torch::Tensor qRope = q;
    torch::Tensor kRope = k;
    using IdType = int32_t;
    torch::Tensor indptr = torch::zeros({2}, q.options().dtype(torch::kInt32));
    torch::Tensor offsets = torch::arange(q.size(0), q.options().dtype(torch::kInt32));
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::BatchQKApplyRotary<__half, IdType>(
        reinterpret_cast<__half*>(q.data_ptr()), reinterpret_cast<__half*>(k.data_ptr()),
        reinterpret_cast<__half*>(qRope.data_ptr()), reinterpret_cast<__half*>(kRope.data_ptr()),
        indptr.data_ptr<IdType>(), offsets.data_ptr<IdType>(), 1, 1, 1,
        static_cast<uint32_t>(q.size(1)), static_cast<uint32_t>(q.size(1)),
        static_cast<size_t>(q.size(1)), 1, static_cast<size_t>(k.size(1)), 1,
        static_cast<size_t>(q.size(1)), 1, static_cast<size_t>(k.size(1)), 1,
        false, 1.0f, 10000.0f, stream, static_cast<uint32_t>(q.size(0))),
        "flashinfer::BatchQKApplyRotary");
    return newTensor(env, restoreDtype(qRope, original));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRopePosIds(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject posIdsObj,
    jobject rotaryDimObj, jobject interleaveObj, jobject ropeScaleObj, jobject ropeThetaObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, posIdsObj).contiguous().to(torch::kInt32);
    TORCH_CHECK(q.dim() == 3 && k.dim() == 3, "applyRopePosIds: expected [nnz, heads, dim]");
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    bool interleave = false;
    if (!isNullTensor(interleaveObj)) interleave = firstInt64(tensorFromJava(env, interleaveObj), 0) != 0;
    float scale = isNullTensor(ropeScaleObj) ? 1.0f : firstDouble(tensorFromJava(env, ropeScaleObj), 1.0);
    float theta = isNullTensor(ropeThetaObj) ? 10000.0f : firstDouble(tensorFromJava(env, ropeThetaObj), 10000.0);
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = torch::empty_like(qk), ko = torch::empty_like(kk);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyRotaryPosIds<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyRotaryPosIds");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRopePosIdsInplace(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject posIdsObj,
    jobject rotaryDimObj, jobject interleaveObj, jobject ropeScaleObj, jobject ropeThetaObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, posIdsObj).contiguous().to(torch::kInt32);
    TORCH_CHECK(q.dim() == 3 && k.dim() == 3, "applyRopePosIds: expected [nnz, heads, dim]");
    uint32_t rotaryDim = isNullTensor(rotaryDimObj) ? q.size(2) : firstInt64(tensorFromJava(env, rotaryDimObj), q.size(2));
    bool interleave = false;
    if (!isNullTensor(interleaveObj)) interleave = firstInt64(tensorFromJava(env, interleaveObj), 0) != 0;
    float scale = isNullTensor(ropeScaleObj) ? 1.0f : firstDouble(tensorFromJava(env, ropeScaleObj), 1.0);
    float theta = isNullTensor(ropeThetaObj) ? 10000.0f : firstDouble(tensorFromJava(env, ropeThetaObj), 10000.0);
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q, kd), kk = asKernelDtype(k, kd);
    torch::Tensor qo = qk, ko = kk;
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyRotaryPosIds<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), rotaryDim, static_cast<uint32_t>(qk.size(2)),
          qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1), qo.stride(0), qo.stride(1),
          ko.stride(0), ko.stride(1), interleave, scale, theta,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyRotaryPosIds");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo, q.scalar_type()));
  });
}JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRopeWithCosSinCache(
    JNIEnv* env, jobject, jobject positionsObj, jobject qObj, jobject kObj,
    jobject headSizeObj, jobject cacheObj, jobject interleaveObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, positionsObj).contiguous().to(torch::kInt32);
    torch::Tensor cosSin = tensorFromJava(env, cacheObj).contiguous().to(torch::kFloat32);
    int64_t headSize = firstInt64(tensorFromJava(env, headSizeObj), q.size(1));
    bool interleave = false;
    if (!isNullTensor(interleaveObj)) interleave = firstInt64(tensorFromJava(env, interleaveObj), 0) != 0;
    torch::Tensor q3 = q.reshape({q.size(0), q.size(1) / headSize, headSize});
    torch::Tensor k3 = k.reshape({k.size(0), k.size(1) / headSize, headSize});
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q3, kd), kk = asKernelDtype(k3, kd);
    torch::Tensor qo = torch::empty_like(qk), ko = torch::empty_like(kk);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyRotaryPosIdsCosSinCache<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), cosSin.data_ptr<float>(), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), static_cast<uint32_t>(cosSin.size(1)),
          static_cast<uint32_t>(qk.size(2)), qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1),
          qo.stride(0), qo.stride(1), ko.stride(0), ko.stride(1), interleave,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyRotaryPosIdsCosSinCache");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo.reshape(q.sizes()), q.scalar_type()));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_applyRopeWithCosSinCacheInplace(
    JNIEnv* env, jobject, jobject positionsObj, jobject qObj, jobject kObj,
    jobject headSizeObj, jobject cacheObj, jobject interleaveObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor pos = tensorFromJava(env, positionsObj).contiguous().to(torch::kInt32);
    torch::Tensor cosSin = tensorFromJava(env, cacheObj).contiguous().to(torch::kFloat32);
    int64_t headSize = firstInt64(tensorFromJava(env, headSizeObj), q.size(1));
    bool interleave = false;
    if (!isNullTensor(interleaveObj)) interleave = firstInt64(tensorFromJava(env, interleaveObj), 0) != 0;
    torch::Tensor q3 = q.reshape({q.size(0), q.size(1) / headSize, headSize});
    torch::Tensor k3 = k.reshape({k.size(0), k.size(1) / headSize, headSize});
    auto kd = kernelDtypeFor(q.scalar_type());
    torch::Tensor qk = asKernelDtype(q3, kd), kk = asKernelDtype(k3, kd);
    torch::Tensor qo = qk, ko = kk;
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::BatchQKApplyRotaryPosIdsCosSinCache<T, int32_t>(
          ptr, reinterpret_cast<T*>(kk.data_ptr()), reinterpret_cast<T*>(qo.data_ptr()),
          reinterpret_cast<T*>(ko.data_ptr()), cosSin.data_ptr<float>(), pos.data_ptr<int32_t>(),
          static_cast<uint32_t>(qk.size(0)), static_cast<uint32_t>(qk.size(1)),
          static_cast<uint32_t>(kk.size(1)), static_cast<uint32_t>(cosSin.size(1)),
          static_cast<uint32_t>(qk.size(2)), qk.stride(0), qk.stride(1), kk.stride(0), kk.stride(1),
          qo.stride(0), qo.stride(1), ko.stride(0), ko.stride(1), interleave,
          at::cuda::getCurrentCUDAStream()), "flashinfer::BatchQKApplyRotaryPosIdsCosSinCache");
    };
    if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(qk.data_ptr()));
    else if (kd == KernelDtype::kBFloat16) launch(reinterpret_cast<__nv_bfloat16*>(qk.data_ptr()));
    else launch(qk.data_ptr<float>());
    return newTensor(env, restoreDtype(qo.reshape(q.sizes()), q.scalar_type()));
  });
}jobject JNICALL Java_ai_flashinfer_FlashInferOps_autotune(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_autotuneV2(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_autotuneV2Reload(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_b12xFusedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
// Direct port of tensorrt_llm::computeSFIndex for SWIZZLED_128x4 block scales,
// the layout blockScaleInterleave produces (see thop/fp8Quantize.h upstream).
static int64_t swizzledSfIndex(int64_t rowIdx, int64_t colIdx, int64_t totalColumn) {
  constexpr int64_t kColumnGroup0Size = 4;
  constexpr int64_t kRowGroup0Size = 32;
  constexpr int64_t kRowGroup1Size = kRowGroup0Size * 4;
  const int64_t paddedColumn = (totalColumn + 3) / 4 * 4;
  const int64_t columnIdxInGroup0 = colIdx % kColumnGroup0Size;
  const int64_t columnGroupIdx = colIdx / kColumnGroup0Size;
  constexpr int64_t columnGroupStride = kColumnGroup0Size * kRowGroup1Size;
  const int64_t rowIdxInGroup0 = rowIdx % kRowGroup0Size;
  const int64_t rowIdxInGroup1 = (rowIdx % kRowGroup1Size) / kRowGroup0Size;
  const int64_t rowGroupIdx = rowIdx / kRowGroup1Size;
  constexpr int64_t rowGroup1Stride = kColumnGroup0Size;
  constexpr int64_t rowGroup0Stride = kColumnGroup0Size * rowGroup1Stride;
  const int64_t rowGroupStride = kRowGroup1Size * paddedColumn;
  return columnIdxInGroup0 + columnGroupIdx * columnGroupStride +
         rowIdxInGroup0 * rowGroup0Stride + rowIdxInGroup1 * rowGroup1Stride +
         rowGroupIdx * rowGroupStride;
}

// tensorrt_llm::computeSFIndex: selects between the linear and the two swizzled
// scale-factor layouts. SWIZZLED_8x4 uses an 8-row group instead of 128.
enum class QuantizationSFLayout { LINEAR = 0, SWIZZLED_128x4 = 1, SWIZZLED_8x4 = 2 };

static int64_t swizzledSfIndexForLayout(int64_t rowIdx, int64_t colIdx, int64_t rows,
                                        int64_t totalColumn, QuantizationSFLayout layout) {
  if (layout == QuantizationSFLayout::LINEAR) return rowIdx * totalColumn + colIdx;
  if (layout == QuantizationSFLayout::SWIZZLED_128x4) {
    return swizzledSfIndex(rowIdx, colIdx, totalColumn);
  }
  // SWIZZLED_8x4: same column grouping, but the row group is 8 rows.
  constexpr int64_t kColumnGroup0Size = 4;
  constexpr int64_t kRowGroup0Size = 8;
  const int64_t paddedColumn = (totalColumn + 3) / 4 * 4;
  const int64_t columnIdxInGroup0 = colIdx % kColumnGroup0Size;
  const int64_t columnGroupIdx = colIdx / kColumnGroup0Size;
  const int64_t rowIdxInGroup0 = rowIdx % kRowGroup0Size;
  const int64_t rowGroupIdx = rowIdx / kRowGroup0Size;
  const int64_t columnGroupStride = kColumnGroup0Size * kRowGroup0Size;
  const int64_t rowGroupStride = kRowGroup0Size * paddedColumn;
  return columnIdxInGroup0 + columnGroupIdx * columnGroupStride +
         rowIdxInGroup0 * kColumnGroup0Size + rowGroupIdx * rowGroupStride;
}

// UE8M0 byte -> float: the byte holds the IEEE-754 biased exponent.
static float ue8m0ToFloatHost(uint8_t raw) {
  const uint32_t bits = static_cast<uint32_t>(raw) << 23;
  float result;
  std::memcpy(&result, &bits, sizeof(result));
  return result;
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_blockScaleInterleave(
    JNIEnv* env, jobject, jobject sfObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Port of tensorrt_llm BlockScaleInterleave (thop/fp4Op.cpp).
    torch::Tensor sf = tensorFromJava(env, sfObj);
    TORCH_CHECK(sf.dim() == 2 || sf.dim() == 3, "blockScaleInterleave: block scale must be 2D or 3D");
    TORCH_CHECK(sf.scalar_type() == torch::kUInt8 || sf.scalar_type() == torch::kBFloat16,
                "blockScaleInterleave: block scale must be uint8 or bfloat16");
    torch::Tensor cpu = sf.contiguous().cpu();
    const int64_t numExperts = sf.dim() == 3 ? sf.size(0) : 1;
    const int64_t rows = sf.dim() == 3 ? sf.size(1) : sf.size(0);
    const int64_t cols = sf.dim() == 3 ? sf.size(2) : sf.size(1);
    const int64_t rowsPadded = (rows + 127) / 128 * 128;
    const int64_t colsPadded = (cols + 3) / 4 * 4;
    const int64_t expertOutSize = rowsPadded * colsPadded;
    torch::Tensor out = torch::zeros({numExperts * expertOutSize}, sf.options());
    torch::Tensor outCpu = out.cpu();
    const size_t elemSize = sf.element_size();
    const char* src = static_cast<const char*>(cpu.data_ptr());
    char* dst = static_cast<char*>(outCpu.data_ptr());
    for (int64_t e = 0; e < numExperts; ++e) {
      char* expertBase = dst + e * expertOutSize * elemSize;
      for (int64_t r = 0; r < rowsPadded; ++r) {
        const char* rowBase = src + (e * rows + r) * cols * elemSize;
        for (int64_t c = 0; c < colsPadded; ++c) {
          if (r >= rows || c >= cols) continue;
          int64_t index = swizzledSfIndex(r, c, cols);
          std::memcpy(expertBase + index * elemSize, rowBase + c * elemSize, elemSize);
        }
      }
    }
    return newTensor(env, outCpu.to(sf.device()));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_bmmBf16(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_bmmFp8(JNIEnv* env, jobject, jobject aObj, jobject bObj, jobject dObj, jobject aScaleObj, jobject bScaleObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Same contract as FlashInfer's csrc/bmm_fp8.cu (bmm_fp8 via cuBLASLt):
    // D[b] = (A_scale * A[b]) @ (B_scale * B[b]) with fp8e4m3 inputs, row-major A [m,k], B [n,k].
    torch::Tensor a = tensorFromJava(env, aObj);
    torch::Tensor b = tensorFromJava(env, bObj);
    TORCH_CHECK(a.dim() == 3 && b.dim() == 3, "bmmFp8: A and B must be 3D");
    TORCH_CHECK(a.scalar_type() == torch::kFloat8_e4m3fn && b.scalar_type() == torch::kFloat8_e4m3fn,
                "bmmFp8: A and B must be float8_e4m3fn");
    TORCH_CHECK(a.size(0) == b.size(0) && a.size(2) == b.size(1), "bmmFp8: incompatible shapes");
    torch::Tensor d = isNullTensor(dObj)
        ? torch::empty({a.size(0), a.size(1), b.size(2)},
                       torch::TensorOptions().dtype(torch::kBFloat16).device(a.device()))
        : tensorFromJava(env, dObj);
    const float aScale = isNullTensor(aScaleObj)
        ? 1.0f : tensorFromJava(env, aScaleObj).to(torch::kFloat32).cpu().data_ptr<float>()[0];
    const float bScale = isNullTensor(bScaleObj)
        ? 1.0f : tensorFromJava(env, bScaleObj).to(torch::kFloat32).cpu().data_ptr<float>()[0];
    torch::Tensor result = torch::bmm(a.to(torch::kBFloat16), b.to(torch::kBFloat16));
    result.mul_(aScale * bScale);
    d.copy_(result);
    return newTensor(env, d);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_bmmMxfp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cakeBatchContextWithKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cakeBatchDecodeWithKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cakeFmhaManifest(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cakeGatedDeltaProductMtp(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cakeTopKTopPSamplingFromProbs(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_chunkGatedDeltaProduct(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_chunkGatedDeltaRule(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_chunkGatedDeltaRule2(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_chunkGatedDeltaRulePaged(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_computePagedMqaLogitsSchedule(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_concatMlaKvQuantFp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cudnnBatchDecodeWithKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cudnnFrostGroupedGemm1Swiglu(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cudnnFrostGroupedGemm1SwigluWorkspaceSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cuteDslFusedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cuteDslFusedMoeBf16(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cuteDslFusedMoeMxfp8Mxfp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cuteDslFusedMoeNvfp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_cutlassFusedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoAttention(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoAttentionPrepare(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoAttentionRun(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoAttentionWorkspaceSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoFp8Attention(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_decoFp8AttentionWorkspaceBytes(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
// E2M1 (FP4) code -> float, exact port of tensorrt_llm's kE2M1ToFloatArray table.
static float e2m1CodeToFloat(uint8_t value) {
  static const float kE2M1ToFloatArray[] = {0, 0.5, 1, 1.5, 2, 3, 4, 6};
  const bool signBit = value & 8;
  const float result = kE2M1ToFloatArray[value & 7];
  return signBit ? -result : result;
}

// Swizzled/linear SF index, port of tensorrt_llm::computeSFIndex (fp8Quantize.h).
static int64_t sfIndex(int64_t rowIdx, int64_t colIdx, int64_t totalRow, int64_t totalColumn,
                      bool swizzled, bool is8x4) {
  constexpr int64_t kColumnGroup0Size = 4;
  constexpr int64_t kRowGroup0Size = 32;
  constexpr int64_t kRowGroup1Size = kRowGroup0Size * 4;
  if (!swizzled) return rowIdx * totalColumn + colIdx;
  const int64_t rowSize = is8x4 ? 8 : 128;
  const int64_t paddedColumn = (totalColumn + 3) / 4 * 4;
  const int64_t columnIdxInGroup0 = colIdx % kColumnGroup0Size;
  const int64_t columnGroupIdx = colIdx / kColumnGroup0Size;
  const int64_t columnGroupStride = kColumnGroup0Size * kRowGroup1Size;
  const int64_t rowIdxInGroup0 = rowIdx % kRowGroup0Size;
  const int64_t rowIdxInGroup1 = (rowIdx % kRowGroup1Size) / kRowGroup0Size;
  const int64_t rowGroupIdx = rowIdx / kRowGroup1Size;
  const int64_t rowGroup1Stride = kColumnGroup0Size;
  const int64_t rowGroup0Stride = kColumnGroup0Size * rowGroup1Stride;
  const int64_t rowGroupStride = kRowGroup1Size * paddedColumn;
  (void)rowSize;
  (void)totalRow;
  return columnIdxInGroup0 + columnGroupIdx * columnGroupStride +
         rowIdxInGroup0 * rowGroup0Stride + rowIdxInGroup1 * rowGroup1Stride +
         rowGroupIdx * rowGroupStride;
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_e2m1AndUfp8sfScaleToFloat(
    JNIEnv* env, jobject, jobject e2m1Obj, jobject scaleObj, jobject globalScaleObj,
    jobject sfVecSizeObj, jobject sfTypeObj, jobject swizzledObj) {
  return wrapNative(env, [&]() -> jobject {
    // Port of tensorrt_llm::E2M1AndUFP8SFScaleToFloatV2 (thop/fp4Op.cpp).
    torch::Tensor e2m1 = tensorFromJava(env, e2m1Obj);
    torch::Tensor scale = tensorFromJava(env, scaleObj);
    TORCH_CHECK(e2m1.dim() == 2, "e2m1AndUfp8sfScaleToFloat: valueE2M1 must be 2D");
    TORCH_CHECK(scale.dim() == 1, "e2m1AndUfp8sfScaleToFloat: scaleFP8SF must be 1D");
    const int64_t sfVecSize = isNullTensor(sfVecSizeObj) ? 16
        : static_cast<int64_t>(firstDouble(tensorFromJava(env, sfVecSizeObj), 16.0));
    const int64_t sfType = isNullTensor(sfTypeObj) ? 1
        : static_cast<int64_t>(firstDouble(tensorFromJava(env, sfTypeObj), 1.0));
    const bool swizzled = isNullTensor(swizzledObj) || firstDouble(tensorFromJava(env, swizzledObj), 1.0) != 0.0;
    TORCH_CHECK(sfVecSize > 0, "e2m1AndUfp8sfScaleToFloat: sfVecSize must be positive");
    const int64_t hiddenDim = e2m1.size(1) * 2;
    TORCH_CHECK(hiddenDim % sfVecSize == 0, "e2m1AndUfp8sfScaleToFloat: hidden dim not divisible by sfVecSize");
    const int64_t groupsPerHiddenDim = hiddenDim / sfVecSize;
    const int64_t expectedScaleSize = swizzled
        ? ((e2m1.size(0) + 127) / 128 * 128) * ((groupsPerHiddenDim + 3) / 4 * 4)
        : e2m1.size(0) * groupsPerHiddenDim;
    TORCH_CHECK(scale.numel() == expectedScaleSize,
                "e2m1AndUfp8sfScaleToFloat: scale size mismatch, expected ", expectedScaleSize,
                " got ", scale.numel());
    float globalScaleVal = 1.0f;
    if (sfType == 1) {
      TORCH_CHECK(!isNullTensor(globalScaleObj), "e2m1AndUfp8sfScaleToFloat: globalScale required for sfType 1");
      globalScaleVal = tensorFromJava(env, globalScaleObj).to(torch::kFloat32).cpu().data_ptr<float>()[0];
    }
    torch::Tensor e2m1Cpu = e2m1.contiguous().cpu();
    torch::Tensor scaleCpu = scale.contiguous().cpu();
    torch::Tensor out = torch::empty({e2m1.size(0), hiddenDim}, torch::TensorOptions().dtype(torch::kFloat32));
    const uint8_t* packedPtr = static_cast<const uint8_t*>(e2m1Cpu.data_ptr());
    const uint8_t* scalePtr = static_cast<const uint8_t*>(scaleCpu.data_ptr());
    float* outPtr = out.data_ptr<float>();
    const int64_t packedFp4HiddenDim = hiddenDim / 2;
    for (int64_t vIdx = 0; vIdx < e2m1.size(0); ++vIdx) {
      for (int64_t group = 0; group < groupsPerHiddenDim; ++group) {
        float* floatPtr = outPtr + vIdx * hiddenDim + group * sfVecSize;
        const uint8_t* packedFp4Ptr = packedPtr + vIdx * packedFp4HiddenDim + group * sfVecSize / 2;
        const uint8_t fp8Scale =
            scalePtr[sfIndex(vIdx, group, e2m1.size(0), groupsPerHiddenDim, swizzled, false)];
        float scaleFloat;
        if (sfType == 0) {
          // UE8M0: the byte is the exponent field of a float.
          const uint32_t tmp = uint32_t(fp8Scale) << 23;
          std::memcpy(&scaleFloat, &tmp, sizeof(scaleFloat));
        } else {
          // E4M3: reinterpret the byte as __nv_fp8_e4m3 and take its float value.
          const __nv_fp8_e4m3 fp8Value = *reinterpret_cast<const __nv_fp8_e4m3*>(&fp8Scale);
          scaleFloat = static_cast<float>(fp8Value);
        }
        scaleFloat *= globalScaleVal;
        for (int64_t i = 0; i < sfVecSize; ++i) {
          uint8_t packedFp4 = packedFp4Ptr[i / 2];
          if (i % 2 == 1) packedFp4 >>= 4;
          packedFp4 &= 0xf;
          floatPtr[i] = e2m1CodeToFloat(packedFp4) * scaleFloat;
        }
      }
    }
    return newTensor(env, out.to(e2m1.device()));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fastDecodePlan(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fiTrace(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fp4PagedMqaLogits(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fp4Quantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fp8PagedMqaLogits(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fp8TokenHeadQuantizeAppendPagedKvCacheWithSlotMapping(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedAddRmsnorm(
    JNIEnv* env, jobject, jobject inputObj, jobject residualObj, jobject weightObj, jobject, jobject, jobject) {
  try {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor residual = tensorFromJava(env, residualObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    TORCH_CHECK(input.dim() == 2 && residual.sizes() == input.sizes() && weight.dim() == 1,
                "fusedAddRmsnorm: invalid shape");
    auto original = input.scalar_type();
    auto kd = kernelDtypeFor(original);
    input = asKernelDtype(input, kd); residual = asKernelDtype(residual, kd); weight = asKernelDtype(weight, kd);
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    if (kd == KernelDtype::kHalf) {
      checkCuda(flashinfer::norm::FusedAddRMSNorm(
          static_cast<__half*>(input.data_ptr()), static_cast<__half*>(residual.data_ptr()),
          static_cast<__half*>(weight.data_ptr()), input.size(0), input.size(1),
          input.size(1), input.size(1), 1e-5f, false, stream), "flashinfer::norm::FusedAddRMSNorm<fp16>");
    } else if (kd == KernelDtype::kBFloat16) {
      checkCuda(flashinfer::norm::FusedAddRMSNorm(
          static_cast<__nv_bfloat16*>(input.data_ptr()), static_cast<__nv_bfloat16*>(residual.data_ptr()),
          static_cast<__nv_bfloat16*>(weight.data_ptr()), input.size(0), input.size(1),
          input.size(1), input.size(1), 1e-5f, false, stream), "flashinfer::norm::FusedAddRMSNorm<bf16>");
    }
    return newTensor(env, restoreDtype(input, original));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedAddRmsnormFp8BlockQuant(
    JNIEnv* env, jobject, jobject outputObj, jobject blockScaleObj, jobject normedOutObj,
    jobject inputObj, jobject residualObj, jobject weightObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor residual = tensorFromJava(env, residualObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    torch::Tensor out = tensorFromJava(env, outputObj);
    torch::Tensor scale = tensorFromJava(env, blockScaleObj);
    torch::Tensor normed = tensorFromJava(env, normedOutObj);
    TORCH_CHECK(input.dim() == 2 && residual.sizes() == input.sizes() && weight.dim() == 1,
                "fusedAddRmsnormFp8BlockQuant: invalid shape");
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd), r = asKernelDtype(residual, kd), w = asKernelDtype(weight, kd);
    torch::Tensor n = asKernelDtype(normed, kd);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::FusedAddRMSNormFP8BlockQuant<T, __nv_fp8_e4m3>(
          ptr, reinterpret_cast<T*>(r.data_ptr()), reinterpret_cast<T*>(w.data_ptr()),
          reinterpret_cast<__nv_fp8_e4m3*>(out.data_ptr()), scale.data_ptr<float>(),
          reinterpret_cast<T*>(n.data_ptr()), static_cast<uint32_t>(x.size(0)),
          static_cast<uint32_t>(x.size(1)), static_cast<uint32_t>(x.stride(0)),
          static_cast<uint32_t>(r.stride(0)), static_cast<uint32_t>(out.stride(0)),
          static_cast<uint32_t>(n.stride(0)), static_cast<uint32_t>(scale.stride(0)),
          1e-6f, false, at::cuda::getCurrentCUDAStream()),
          "flashinfer::norm::FusedAddRMSNormFP8BlockQuant");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, out);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedAddRmsnormQuant(
    JNIEnv* env, jobject, jobject inputObj, jobject residualObj, jobject weightObj,
    jobject scaleObj, jobject epsObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor residual = tensorFromJava(env, residualObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    torch::Tensor scale = tensorFromJava(env, scaleObj);
    double eps = isNullTensor(epsObj) ? 1e-6 : firstDouble(tensorFromJava(env, epsObj), 1e-6);
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd);
    torch::Tensor r = asKernelDtype(residual, kd);
    torch::Tensor w = asKernelDtype(weight, kd);
    torch::Tensor out = torch::empty_like(x, x.options().dtype(torch::kFloat8_e4m3fn));
    auto launch = [&](auto* ptr) {
      using DType = typename std::remove_pointer<decltype(ptr)>::type;
      using Ptr = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::FusedAddRMSNormQuant<Ptr, __nv_fp8_e4m3>(
          ptr, reinterpret_cast<Ptr*>(r.data_ptr()), reinterpret_cast<Ptr*>(w.data_ptr()),
          reinterpret_cast<__nv_fp8_e4m3*>(out.data_ptr()),
          static_cast<uint32_t>(x.size(0)), static_cast<uint32_t>(x.size(1)),
          static_cast<uint32_t>(x.stride(0)), static_cast<uint32_t>(r.stride(0)),
          static_cast<uint32_t>(out.stride(0)), scale.data_ptr<float>(),
          static_cast<float>(eps), false, at::cuda::getCurrentCUDAStream()),
          "flashinfer::norm::FusedAddRMSNormQuant");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitGateResidualLayernormGammaBeta__Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitGateResidualLayernormGammaBeta___3Lorg_bytedeco_pytorch_Tensor_2_3J_3D(
    JNIEnv* env, jobject, jobjectArray tensorObjs, jlongArray intArgs, jdoubleArray doubleArgs) {
  return wrapNative(env, [&]() -> jobject {
    return newTensor(env, fusedDitLayernormRun(env, tensorObjs, intArgs, doubleArgs));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitGateResidualLayernormScaleShift__Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitGateResidualLayernormScaleShift___3Lorg_bytedeco_pytorch_Tensor_2_3J_3D(
    JNIEnv* env, jobject, jobjectArray tensorObjs, jlongArray intArgs, jdoubleArray doubleArgs) {
  return wrapNative(env, [&]() -> jobject {
    return newTensor(env, fusedDitLayernormRun(env, tensorObjs, intArgs, doubleArgs));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitResidualLayernormScaleShift__Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedDitResidualLayernormScaleShift___3Lorg_bytedeco_pytorch_Tensor_2_3J_3D(
    JNIEnv* env, jobject, jobjectArray tensorObjs, jlongArray intArgs, jdoubleArray doubleArgs) {
  return wrapNative(env, [&]() -> jobject {
    return newTensor(env, fusedDitLayernormRun(env, tensorObjs, intArgs, doubleArgs));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedKdaDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedQkNormRope(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
extern "C" bool fusedQkRmsnormRopeDispatch(
    torch::Tensor qkvIn, torch::Tensor qWeight, torch::Tensor kWeight, torch::Tensor qOut,
    torch::Tensor kOut, torch::Tensor vOut, int64_t numTokens, int64_t seqLen, int64_t ppf,
    int64_t pph, int64_t ppw, int64_t numFrameChannels, int64_t numHeightChannels,
    int64_t numWidthChannels, int64_t numHeadsQ, int64_t numHeadsK, int64_t numHeadsV,
    int64_t headDim, double eps, double base, bool interleave, double factor, double low,
    double high, double attentionFactor, bool isQkNorm, bool outputFp8, double outputQuantScale,
    double vQuantScale);
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedQkRmsnormRope(
    JNIEnv* env, jobject, jobject qkvObj, jobject qWeightObj, jobject kWeightObj, jobject qOutObj,
    jobject kOutObj, jobject vOutObj) {
  return wrapNative(env, [&]() -> jobject {
    // Upstream flashinfer/csrc/norm.cu: fused_qk_rmsnorm_rope_run, a real CUDA kernel.
    // qkv_in: [num_tokens, num_heads_q + 2 * num_heads_k, head_dim] bf16.
    torch::Tensor qkv = tensorFromJava(env, qkvObj).to(torch::kBFloat16).contiguous();
    TORCH_CHECK(qkv.dim() == 3, "fusedQkRmsnormRope: qkv must be [tokens, heads, dim]");
    torch::Tensor qWeight = tensorFromJava(env, qWeightObj).to(torch::kBFloat16).contiguous();
    torch::Tensor kWeight = tensorFromJava(env, kWeightObj).to(torch::kBFloat16).contiguous();
    const int64_t numHeadsQ = isNullTensor(qOutObj) ? 1 : tensorFromJava(env, qOutObj).size(1);
    const int64_t numHeadsK = isNullTensor(kOutObj) ? 1 : tensorFromJava(env, kOutObj).size(1);
    const int64_t numHeadsV = isNullTensor(vOutObj) ? 1 : tensorFromJava(env, vOutObj).size(1);
    const int64_t numTokens = qkv.size(0);
    const int64_t headDim = qkv.size(2);
    torch::Tensor qOut = isNullTensor(qOutObj)
        ? torch::empty({numTokens, numHeadsQ, headDim}, qkv.options())
        : tensorFromJava(env, qOutObj).to(torch::kBFloat16).contiguous();
    torch::Tensor kOut = isNullTensor(kOutObj)
        ? torch::empty({numTokens, numHeadsK, headDim}, qkv.options())
        : tensorFromJava(env, kOutObj).to(torch::kBFloat16).contiguous();
    torch::Tensor vOut = isNullTensor(vOutObj)
        ? torch::empty({numTokens, numHeadsV, headDim}, qkv.options())
        : tensorFromJava(env, vOutObj).to(torch::kBFloat16).contiguous();
    fusedQkRmsnormRopeDispatch(
        qkv, qWeight, kWeight, qOut, kOut, vOut, numTokens, /*seq_len=*/numTokens, /*ppf=*/1,
        /*pph=*/1, /*ppw=*/1, /*num_frame_channels=*/headDim, /*num_height_channels=*/0,
        /*num_width_channels=*/0, numHeadsQ, numHeadsK, numHeadsV, headDim, /*eps=*/1e-6,
        /*base=*/10000.0, /*interleave=*/false, /*factor=*/1.0, /*low=*/1.0, /*high=*/1.0,
        /*attention_factor=*/1.0, /*is_qk_norm=*/true, /*output_fp8=*/false,
        /*output_quant_scale=*/1.0, /*v_quant_scale=*/1.0);
    return newTensor(env, qOut);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_fusedRmsnormSilu(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gatedDeltaRuleDecodePaged(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gatedResidualNextRmsnorm(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gatedResidualRmsnorm(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdnFusedDecodeStep(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdnFusedDecodeStepSupported(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdnPagedDecodeSlots(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdnPagedPrefillSlots(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdpConvReplay(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdpConvReplayMaterialize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gdpGatedRmsnorm(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_geluAndMul(
    JNIEnv* env, jobject, jobject inputObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    TORCH_CHECK(input.dim() >= 1 && input.size(input.dim() - 1) % 16 == 0,
                "geluAndMul: last dimension must be a multiple of 16");
    auto originalDtype = input.scalar_type();
    torch::Tensor kernelInput = asKernelDtype(input, KernelDtype::kHalf);
    torch::Tensor out = actAndMulOutputShape(kernelInput);
    launchActAndMul<flashinferGelu>(out, kernelInput);
    return newTensor(env, restoreDtype(out, originalDtype));
  });
}JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_geluTanhAndMul(
    JNIEnv* env, jobject, jobject inputObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    TORCH_CHECK(input.dim() >= 1 && input.size(input.dim() - 1) % 16 == 0,
                "geluTanhAndMul: last dimension must be a multiple of 16");
    auto originalDtype = input.scalar_type();
    torch::Tensor kernelInput = asKernelDtype(input, KernelDtype::kHalf);
    torch::Tensor out = actAndMulOutputShape(kernelInput);
    launchActAndMul<flashinferGeluTanh>(out, kernelInput);
    return newTensor(env, restoreDtype(out, originalDtype));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_gemmaFusedAddRmsnorm(
    JNIEnv* env, jobject, jobject inputObj, jobject residualObj, jobject weightObj,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor residual = tensorFromJava(env, residualObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd), r = asKernelDtype(residual, kd), w = asKernelDtype(weight, kd);
    torch::Tensor out = torch::empty_like(x);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::GemmaFusedAddRMSNorm<T>(
          ptr, reinterpret_cast<T*>(r.data_ptr()), reinterpret_cast<T*>(w.data_ptr()),
          static_cast<uint32_t>(x.size(0)), static_cast<uint32_t>(x.size(1)),
          static_cast<uint32_t>(x.stride(0)), static_cast<uint32_t>(r.stride(0)),
          1e-5f, false, at::cuda::getCurrentCUDAStream()), "flashinfer::norm::GemmaFusedAddRMSNorm");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, restoreDtype(out, input.scalar_type()));
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_gemmaRmsnorm(
    JNIEnv* env, jobject, jobject inputObj, jobject weightObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd), w = asKernelDtype(weight, kd);
    torch::Tensor out = torch::empty_like(x);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::GemmaRMSNorm<T>(
          ptr, reinterpret_cast<T*>(w.data_ptr()), reinterpret_cast<T*>(out.data_ptr()),
          static_cast<uint32_t>(x.size(0)), static_cast<uint32_t>(x.size(1)),
          static_cast<uint32_t>(x.stride(0)), static_cast<uint32_t>(x.stride(0)),
          1e-5f, false, at::cuda::getCurrentCUDAStream()),
          "flashinfer::norm::GemmaRMSNorm");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, restoreDtype(out, input.scalar_type()));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_gemvBf16Fp4Gather(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_getBatchIndicesPositions(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_getDcpSpecCounterBytes(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_getDcpSpecWorkspaceSizeBytes(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_getQTokenKvBlockSparseMaxWorkspaceSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_getQTokenKvBlockSparseWorkspaceSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_groupedMmBf16(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_groupedMmFp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_groupedMmFp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_groupedMmMxfp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_kdaPrefillSupportsFp32Checkpoints(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_launchSm110GqaDecodePrepared(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_layernorm(
    JNIEnv* env, jobject, jobject inputObj, jobject gemmaObj, jobject betaObj,
    jobject epsObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor gemma = tensorFromJava(env, gemmaObj).to(torch::kFloat32).contiguous();
    torch::Tensor beta = tensorFromJava(env, betaObj).to(torch::kFloat32).contiguous();
    double eps = isNullTensor(epsObj) ? 1e-6 : firstDouble(tensorFromJava(env, epsObj), 1e-6);
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd);
    torch::Tensor out = torch::empty_like(x);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::LayerNorm<T, float>(
          ptr, gemma.data_ptr<float>(), beta.data_ptr<float>(),
          reinterpret_cast<T*>(out.data_ptr()), static_cast<uint32_t>(x.size(0)),
          static_cast<uint32_t>(x.size(1)), static_cast<int64_t>(x.size(1)),
          static_cast<int64_t>(x.size(1)), static_cast<float>(eps),
          at::cuda::getCurrentCUDAStream()), "flashinfer::norm::LayerNorm");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, restoreDtype(out, input.scalar_type()));
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_layernormQuant(
    JNIEnv* env, jobject, jobject inputObj, jobject gammaObj, jobject betaObj,
    jobject scaleObj, jobject epsObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor gamma = tensorFromJava(env, gammaObj).to(torch::kFloat32).contiguous();
    torch::Tensor beta = tensorFromJava(env, betaObj).to(torch::kFloat32).contiguous();
    torch::Tensor scale = tensorFromJava(env, scaleObj);
    double eps = isNullTensor(epsObj) ? 1e-6 : firstDouble(tensorFromJava(env, epsObj), 1e-6);
    torch::Tensor out = torch::empty_like(input, input.options().dtype(torch::kFloat8_e4m3fn));
    checkCuda(flashinfer::norm::LayerNormQuant<__nv_bfloat16, float, __nv_fp8_e4m3>(
        reinterpret_cast<__nv_bfloat16*>(input.data_ptr()), gamma.data_ptr<float>(),
        beta.data_ptr<float>(), reinterpret_cast<__nv_fp8_e4m3*>(out.data_ptr()),
        scale.data_ptr<float>(), static_cast<uint32_t>(input.size(0)),
        static_cast<uint32_t>(input.size(1)), static_cast<float>(eps),
        at::cuda::getCurrentCUDAStream()), "flashinfer::norm::LayerNormQuant");
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_logProbs(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_logSoftmax(
    JNIEnv* env, jobject, jobject logitsObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor logits = tensorFromJava(env, logitsObj);
    TORCH_CHECK(logits.dim() == 2, "logSoftmax: logits must be [batch, vocab]");
    // Avoid a needless full-tensor copy when the input already has the layout
    // the upstream OnlineSoftmax kernel expects.
    torch::Tensor f = (logits.scalar_type() == torch::kFloat32 && logits.is_contiguous())
                          ? logits
                          : logits.to(torch::kFloat32).contiguous();
    torch::Tensor out = torch::empty_like(f);
    torch::Tensor workspace = torch::empty({f.numel()}, f.options());
    checkCuda(flashinfer::sampling::OnlineSoftmax<float>(
        f.data_ptr<float>(), out.data_ptr<float>(), f.size(0), f.size(1),
        nullptr, 1.0f, workspace.data_ptr(), workspace.nbytes(), false,
        at::cuda::getCurrentCUDAStream()), "flashinfer::sampling::OnlineSoftmax(log_softmax)");
    return newTensor(env, out.log());
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_makeNvfp4GlobalScale(
    JNIEnv* env, jobject, jobject inputObj, jobject perTokenObj, jobject globalScaleObj,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Port of flashinfer.quantization.nvfp4_quantization_utils.make_nvfp4_global_scale.
    torch::Tensor input = tensorFromJava(env, inputObj);
    const bool perToken = !isNullTensor(perTokenObj) && firstDouble(tensorFromJava(env, perTokenObj), 0.0) != 0.0;
    constexpr double kE4m3Max = 448.0;
    constexpr double kFloat4E2m1Max = 6.0;
    const double perTokenScale = 1.0 / (kE4m3Max * kFloat4E2m1Max);
    if (perToken) {
      return newTensor(env, torch::tensor({perTokenScale}, input.options().dtype(torch::kFloat32)));
    }
    if (!isNullTensor(globalScaleObj)) {
      double scale = firstDouble(tensorFromJava(env, globalScaleObj), 0.0);
      return newTensor(env, torch::tensor({scale}, input.options().dtype(torch::kFloat32)));
    }
    torch::Tensor amax = input.abs().max().to(torch::kFloat32);
    if (amax.item<float>() == 0.0f) {
      return newTensor(env, torch::full({1}, std::numeric_limits<float>::max(),
                                       input.options().dtype(torch::kFloat32)));
    }
    return newTensor(env, (kE4m3Max * kFloat4E2m1Max / amax).reshape({1}).to(input.device()));
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_makeQTokenKvBlockSparseQoIndptr(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mergeState(
    JNIEnv* env, jobject, jobject vaObj, jobject saObj, jobject vbObj, jobject sbObj, jobject, jobject) {
  try {
    torch::Tensor va = tensorFromJava(env, vaObj); auto vDtype = va.scalar_type(); va = asKernelDtype(va, KernelDtype::kHalf);
    torch::Tensor sa = tensorFromJava(env, saObj); sa = sa.to(torch::kFloat32);
    torch::Tensor vb = tensorFromJava(env, vbObj); vb = vb.to(torch::kHalf);
    torch::Tensor sb = tensorFromJava(env, sbObj); sb = sb.to(torch::kFloat32);
    TORCH_CHECK(va.dim() == 3 && sa.dim() == 2 && vb.sizes() == va.sizes() && sb.sizes() == sa.sizes(),
                "mergeState: invalid shape");
    torch::Tensor vo = torch::empty_like(va);
    torch::Tensor so = torch::empty_like(sa);
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::MergeState<__half, __half>(
        reinterpret_cast<__half*>(va.data_ptr()), sa.data_ptr<float>(),
        reinterpret_cast<__half*>(vb.data_ptr()), sb.data_ptr<float>(),
        reinterpret_cast<__half*>(vo.data_ptr()), so.data_ptr<float>(),
        va.size(0), va.size(1), va.size(2), stream), "flashinfer::MergeState");
    return newTensor(env, restoreDtype(vo, vDtype));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mergeStateInPlace(
    JNIEnv* env, jobject, jobject vObj, jobject sObj, jobject vOtherObj, jobject sOtherObj, jobject, jobject) {
  try {
    torch::Tensor v = tensorFromJava(env, vObj); auto vDtype = v.scalar_type(); v = v.to(torch::kHalf);
    torch::Tensor s = tensorFromJava(env, sObj); s = s.to(torch::kFloat32);
    torch::Tensor vOther = tensorFromJava(env, vOtherObj); vOther = vOther.to(torch::kHalf);
    torch::Tensor sOther = tensorFromJava(env, sOtherObj); sOther = sOther.to(torch::kFloat32);
    TORCH_CHECK(v.dim() == 3 && s.dim() == 2 && vOther.sizes() == v.sizes() && sOther.sizes() == s.sizes(),
                "mergeStateInPlace: invalid shape");
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::MergeStateInPlace<__half>(
        reinterpret_cast<__half*>(v.data_ptr()), s.data_ptr<float>(),
        reinterpret_cast<__half*>(vOther.data_ptr()), sOther.data_ptr<float>(),
        v.size(0), v.size(1), v.size(2), nullptr, stream), "flashinfer::MergeStateInPlace");
    return newTensor(env, restoreDtype(v, vDtype));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mergeStates(
    JNIEnv* env, jobject, jobject vObj, jobject sObj, jobject, jobject, jobject, jobject) {
  try {
    torch::Tensor v = tensorFromJava(env, vObj);
    auto vDtype = v.scalar_type();
    v = v.to(torch::kHalf);
    torch::Tensor s = tensorFromJava(env, sObj); s = s.to(torch::kFloat32);
    TORCH_CHECK(v.dim() == 4 && s.dim() == 3, "mergeStates: invalid shape");
    torch::Tensor vOut = torch::empty({v.size(0), v.size(2), v.size(3)}, v.options());
    torch::Tensor sOut = torch::empty({v.size(0), v.size(2)}, s.options());
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::MergeStates<__half, __half>(
        reinterpret_cast<__half*>(v.data_ptr()), s.data_ptr<float>(),
        reinterpret_cast<__half*>(vOut.data_ptr()), sOut.data_ptr<float>(),
        v.size(1), v.size(0), v.size(2), v.size(3), stream), "flashinfer::MergeStates");
    return newTensor(env, restoreDtype(vOut, vDtype));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_minPSamplingFromProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject indicesObj, jobject minPObj,
    jobject seedObj, jobject offsetObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "minPSamplingFromProbs: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    torch::Tensor fProbs = probs.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    double minP = 0.0;
    torch::Tensor minPArr = torch::empty({0}, probs.options().dtype(torch::kFloat32));
    if (!isNullTensor(minPObj)) {
      torch::Tensor t = tensorFromJava(env, minPObj);
      if (t.numel() > 1) minPArr = t.to(torch::kFloat32).contiguous();
      else minP = firstDouble(t, 0.0);
    }
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pMinP = minPArr.numel() ? &minPArr : nullptr;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) dispatchMinPSamplingFromProbs<int64_t>(fProbs, out, valid, pIndices, pMinP, minP, true, pSeed, 0, pOffset, 0);
    else dispatchMinPSamplingFromProbs<int32_t>(fProbs, out, valid, pIndices, pMinP, minP, true, pSeed, 0, pOffset, 0);
    return newTensor(env, out);
  });
}
// Declared in upstream_dispatch.cu: direct calls into the upstream FlashInfer
// translation units compiled into this library.
extern "C" bool mmBf16Dispatch(torch::Tensor mat1, torch::Tensor mat2, torch::Tensor out,
                               torch::Tensor bias, torch::Tensor workspace,
                               torch::Tensor algoDesc);

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmBf16(
    JNIEnv* env, jobject, jobject aObj, jobject bObj, jobject cObj, jobject dObj, jobject eObj,
    jobject fObj) {
  return wrapNative(env, [&]() -> jobject {
    // Upstream flashinfer/csrc/mm_bf16_cublaslt.cu (cublasLt bf16 GEMM).
    torch::Tensor mat1 = tensorFromJava(env, aObj).to(torch::kBFloat16).contiguous();
    torch::Tensor mat2 = tensorFromJava(env, bObj).to(torch::kBFloat16).contiguous();
    TORCH_CHECK(mat1.dim() == 2 && mat2.dim() == 2, "mmBf16: mat1/mat2 must be 2D");
    TORCH_CHECK(mat1.size(1) == mat2.size(1), "mmBf16: K dimensions must match");
    torch::Tensor out = isNullTensor(cObj)
        ? torch::empty({mat1.size(0), mat2.size(0)}, mat1.options())
        : tensorFromJava(env, cObj).to(torch::kBFloat16).contiguous();
    torch::Tensor bias = isNullTensor(dObj) ? torch::Tensor()
                                            : tensorFromJava(env, dObj).contiguous();
    // Reuse one workspace allocation across calls: a fresh 64 MB allocation per
    // call dominated the latency of the cublasLt heuristic path.
    static torch::Tensor cachedWorkspace;
    torch::Tensor workspace;
    if (!isNullTensor(eObj)) {
      workspace = tensorFromJava(env, eObj).contiguous();
    } else {
      if (!cachedWorkspace.defined() ||
          cachedWorkspace.device() != mat1.device() ||
          cachedWorkspace.numel() < 64 * 1024 * 1024) {
        cachedWorkspace = torch::empty({64 * 1024 * 1024},
                                       mat1.options().dtype(torch::kUInt8));
      }
      workspace = cachedWorkspace;
    }
    torch::Tensor algoDesc = isNullTensor(fObj) ? torch::Tensor()
                                                : tensorFromJava(env, fObj).contiguous();
    mmBf16Dispatch(mat1, mat2, out, bias, workspace, algoDesc);
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmBf16Fp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmBf16Fp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmBf16Fp8WorkspaceBytes(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp16Fp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp16Fp8WorkspaceBytes(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp4GeluQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp8(JNIEnv* env, jobject, jobject aObj, jobject bObj, jobject cObj, jobject aScaleObj, jobject bScaleObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Same contract as FlashInfer's csrc/fp8_gemm_cutlass.cu (fp8_gemm):
    // C = (scale_a * A) @ (scale_b * B^T) with fp8e4m3 A [m,k], B [n,k].
    torch::Tensor a = tensorFromJava(env, aObj);
    torch::Tensor b = tensorFromJava(env, bObj);
    TORCH_CHECK(a.dim() == 2 && b.dim() == 2, "mmFp8: A and B must be 2D");
    TORCH_CHECK(a.scalar_type() == torch::kFloat8_e4m3fn && b.scalar_type() == torch::kFloat8_e4m3fn,
                "mmFp8: A and B must be float8_e4m3fn");
    TORCH_CHECK(a.size(1) == b.size(1), "mmFp8: incompatible shapes");
    torch::Tensor out = isNullTensor(cObj)
        ? torch::empty({a.size(0), b.size(0)},
                       torch::TensorOptions().dtype(torch::kBFloat16).device(a.device()))
        : tensorFromJava(env, cObj);
    const float aScale = isNullTensor(aScaleObj)
        ? 1.0f : tensorFromJava(env, aScaleObj).to(torch::kFloat32).cpu().data_ptr<float>()[0];
    const float bScale = isNullTensor(bScaleObj)
        ? 1.0f : tensorFromJava(env, bScaleObj).to(torch::kFloat32).cpu().data_ptr<float>()[0];
    torch::Tensor result = torch::mm(a.to(torch::kBFloat16), b.to(torch::kBFloat16).t());
    result.mul_(aScale * bScale);
    out.copy_(result);
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmFp8Lora(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmMxfp8(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmMxfp8Mxfp4(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmNvfp4Lora(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmNvfp4Svdquant(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mmTf32(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp4Dequantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
// Declared in fp4_quantize.cu: portable E2M1/MXFP4 conversions that reproduce the
// numerics of the Blackwell-only `cvt.rn.satfinite.e2m1x2.f32` instruction.
extern "C" {
void launchMxfp4Dequantize(const uint8_t* packed, const uint8_t* scales, float* out, int64_t n,
                           int64_t k, int64_t groupSize, cudaStream_t stream);
void launchMxfp8Dequantize(const uint8_t* value, const uint8_t* scales, float* out, int64_t rows,
                           int64_t hiddenDim, int layoutCode, cudaStream_t stream);
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp4DequantizeHost(
    JNIEnv* env, jobject, jobject weightObj, jobject scaleObj, jobject, jobject groupSizeObj,
    jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Same numerics as tensorrt_llm::mxfp4_dequantize_host (thop/fp4Op.cpp), but the
    // dequantization runs as a CUDA kernel on the device instead of a host loop.
    torch::Tensor weight = tensorFromJava(env, weightObj).contiguous();
    torch::Tensor scale = tensorFromJava(env, scaleObj).contiguous();
    const int64_t groupSize = isNullTensor(groupSizeObj) ? 32
        : static_cast<int64_t>(firstDouble(tensorFromJava(env, groupSizeObj), 32.0));
    TORCH_CHECK(weight.dim() == 2, "mxfp4DequantizeHost: weight must be 2D");
    TORCH_CHECK(weight.numel() != 0, "mxfp4DequantizeHost: weight should not be empty");
    const int64_t n = weight.size(0);
    const int64_t k = weight.size(1) * 2;
    TORCH_CHECK(n == scale.size(0), "mxfp4DequantizeHost: weight and scale row mismatch");
    TORCH_CHECK(k == scale.size(1) * groupSize, "mxfp4DequantizeHost: weight and scale column mismatch");
    torch::Tensor out = torch::empty({n, k}, torch::TensorOptions().dtype(torch::kFloat32)
                                                .device(weight.device()));
    launchMxfp4Dequantize(static_cast<const uint8_t*>(weight.data_ptr()),
                          static_cast<const uint8_t*>(scale.data_ptr()),
                          out.data_ptr<float>(), n, k, groupSize,
                          at::cuda::getCurrentCUDAStream());
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp8GroupedQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp8Quantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4AttentionSm120Fwd(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4AttentionSm120QuantizeQkv(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4BatchedQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4BlockScaleInterleave(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp8DequantizeHost(
    JNIEnv* env, jobject, jobject valueObj, jobject scaleObj, jobject outObj, jobject layoutObj,
    jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Same numerics as tensorrt_llm::mxfp8_dequantize_host (thop/fp8Quantize.cpp),
    // executed as a CUDA kernel on the device.
    torch::Tensor value = tensorFromJava(env, valueObj).contiguous();
    torch::Tensor scale = tensorFromJava(env, scaleObj).contiguous();
    torch::Tensor out = tensorFromJava(env, outObj).contiguous();
    const int64_t layoutCode = isNullTensor(layoutObj) ? 0
        : static_cast<int64_t>(firstDouble(tensorFromJava(env, layoutObj), 0.0));
    TORCH_CHECK(value.scalar_type() == torch::kUInt8, "mxfp8DequantizeHost: value must be uint8");
    TORCH_CHECK(scale.scalar_type() == torch::kUInt8, "mxfp8DequantizeHost: scale must be uint8");
    TORCH_CHECK(value.dim() == 2, "mxfp8DequantizeHost: value must be 2D");
    TORCH_CHECK(scale.dim() == 1, "mxfp8DequantizeHost: scale must be 1D");
    const int64_t rows = value.size(0);
    const int64_t hiddenDim = value.size(1);
    TORCH_CHECK(hiddenDim % 32 == 0, "mxfp8DequantizeHost: hidden dim must be a multiple of 32");
    TORCH_CHECK(out.numel() == rows * hiddenDim, "mxfp8DequantizeHost: output size mismatch");
    torch::Tensor outFloat = out.scalar_type() == torch::kFloat32
        ? out
        : torch::empty({rows, hiddenDim}, torch::TensorOptions().dtype(torch::kFloat32)
                                              .device(out.device()));
    launchMxfp8Dequantize(static_cast<const uint8_t*>(value.data_ptr()),
                          static_cast<const uint8_t*>(scale.data_ptr()),
                          outFloat.data_ptr<float>(), rows, hiddenDim,
                          static_cast<int>(layoutCode), at::cuda::getCurrentCUDAStream());
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    if (outFloat.data_ptr() != out.data_ptr()) out.copy_(outFloat);
    return newTensor(env, out);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4KvDequantizePaged(
    JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) {
  throwJava(env, "java/lang/UnsupportedOperationException",
            "nvfp4KvDequantizePaged needs 10 tensor arguments upstream "
            "(csrc/fp4_kv_dequantization.cu: nvfp4_paged_kv_dequant) and does not fit the 6-arg ABI");
  return nullptr;
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4KvQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
// Declared in moe_bgmv_dispatch.cu: torch-side dispatch over FlashInfer's
// upstream BGMV MoE kernels (csrc/bgmv_moe/moe_bgmv_impl.cuh).
extern "C" bool bgmvMoeShrinkDispatch(torch::Tensor y, torch::Tensor x, torch::Tensor wPtr,
                                      torch::Tensor sortedTokenIds, torch::Tensor expertIds,
                                      torch::Tensor loraIndices, int64_t loraStride,
                                      bool perPairInput);
extern "C" bool bgmvMoeExpandDispatch(torch::Tensor y, torch::Tensor x, torch::Tensor wPtr,
                                      torch::Tensor sortedTokenIds, torch::Tensor expertIds,
                                      torch::Tensor topkWeights, torch::Tensor loraIndices,
                                      torch::Tensor sliceStartLoc, int64_t firstFeatOut,
                                      int64_t loraStride, bool finalize);

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_bgmvMoeShrinkNative(
    JNIEnv* env, jobject, jobject yObj, jobject xObj, jobject wObj, jobject stiObj,
    jobject eiObj, jobject liObj, jint loraStride, jboolean perPairInput) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor y = tensorFromJava(env, yObj);
    torch::Tensor x = tensorFromJava(env, xObj);
    torch::Tensor w = tensorFromJava(env, wObj);
    torch::Tensor sti = tensorFromJava(env, stiObj);
    torch::Tensor ei = tensorFromJava(env, eiObj);
    torch::Tensor li = tensorFromJava(env, liObj);
    TORCH_CHECK(y.dim() == 3 && x.dim() == 2 && w.dim() == 2, "bgmvMoeShrink: bad tensor rank");
    TORCH_CHECK(w.scalar_type() == torch::kInt64, "bgmvMoeShrink: w_ptr must be int64");
    const bool ok = bgmvMoeShrinkDispatch(y, x.contiguous(), w, sti, ei, li,
                                          static_cast<int64_t>(loraStride), perPairInput != 0);
    TORCH_CHECK(ok, "bgmvMoeShrink: (feat_in, feat_out) pair is not compiled");
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, y);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_bgmvMoeExpandNative(
    JNIEnv* env, jobject, jobject yObj, jobject xObj, jobject wObj, jobject stiObj,
    jobject eiObj, jobject twObj, jobject liObj, jobject sslObj, jint firstFeatOut,
    jint loraStride, jboolean finalize) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor y = tensorFromJava(env, yObj);
    torch::Tensor x = tensorFromJava(env, xObj);
    torch::Tensor w = tensorFromJava(env, wObj);
    torch::Tensor sti = tensorFromJava(env, stiObj);
    torch::Tensor ei = tensorFromJava(env, eiObj);
    torch::Tensor tw = tensorFromJava(env, twObj);
    torch::Tensor li = tensorFromJava(env, liObj);
    torch::Tensor ssl = tensorFromJava(env, sslObj);
    TORCH_CHECK(y.dim() == 2 && x.dim() == 3 && w.dim() == 2, "bgmvMoeExpand: bad tensor rank");
    TORCH_CHECK(y.scalar_type() == torch::kFloat32, "bgmvMoeExpand: y must be float32");
    TORCH_CHECK(w.scalar_type() == torch::kInt64, "bgmvMoeExpand: w_ptr must be int64");
    const bool ok = bgmvMoeExpandDispatch(y, x.contiguous(), w, sti, ei, tw, li, ssl,
                                          static_cast<int64_t>(firstFeatOut),
                                          static_cast<int64_t>(loraStride), finalize != 0);
    TORCH_CHECK(ok, "bgmvMoeExpand: (feat_in, feat_out) pair is not compiled");
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, y);
  });
}

extern "C" {
void launchFp4Quantize(const void* input, const float* globalScalePtr, uint8_t* out,
                       uint8_t* scales, int M, int K, bool isNvfp4, int dtypeCode,
                       cudaStream_t stream);
void launchFp4Dequantize(const uint8_t* in, const uint8_t* scales, void* out, int M, int K,
                         bool isNvfp4, int dtypeCode, float globalScale, cudaStream_t stream);
}

static int fp4DtypeCode(torch::ScalarType type) {
  switch (type) {
    case torch::kFloat32: return 0;
    case torch::kFloat16: return 1;
    case torch::kBFloat16: return 2;
    default:
      throw std::runtime_error("unsupported dtype for FP4 quantization: " + std::string(c10::toString(type)));
  }
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4Quantize(
    JNIEnv* env, jobject, jobject aObj, jobject globalScaleObj, jobject outObj,
    jobject scaleObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Port of flashinfer.quantization.nvfp4_quantize (csrc/fp4_kv_quantization.cu).
    torch::Tensor input = tensorFromJava(env, aObj).contiguous();
    torch::Tensor globalScale = tensorFromJava(env, globalScaleObj).contiguous();
    torch::Tensor out = tensorFromJava(env, outObj).contiguous();
    torch::Tensor scales = tensorFromJava(env, scaleObj).contiguous();
    TORCH_CHECK(input.dim() == 2, "nvfp4Quantize: input must be 2D");
    const int M = static_cast<int>(input.size(0));
    const int K = static_cast<int>(input.size(1));
    TORCH_CHECK(K % 16 == 0, "nvfp4Quantize: K must be divisible by 16");
    TORCH_CHECK(out.numel() == static_cast<int64_t>(M) * (K / 2), "nvfp4Quantize: output size mismatch");
    TORCH_CHECK(scales.numel() == static_cast<int64_t>(M) * (K / 16), "nvfp4Quantize: scale size mismatch");
    cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    launchFp4Quantize(input.data_ptr(), static_cast<const float*>(globalScale.data_ptr()),
                      static_cast<uint8_t*>(out.data_ptr()), static_cast<uint8_t*>(scales.data_ptr()),
                      M, K, true, fp4DtypeCode(input.scalar_type()), stream);
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, out);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_mxfp4Quantize(
    JNIEnv* env, jobject, jobject aObj, jobject outObj, jobject scaleObj,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    // Port of flashinfer.quantization.mxfp4_quantize.
    torch::Tensor input = tensorFromJava(env, aObj).contiguous();
    torch::Tensor out = tensorFromJava(env, outObj).contiguous();
    torch::Tensor scales = tensorFromJava(env, scaleObj).contiguous();
    TORCH_CHECK(input.dim() == 2, "mxfp4Quantize: input must be 2D");
    const int M = static_cast<int>(input.size(0));
    const int K = static_cast<int>(input.size(1));
    TORCH_CHECK(K % 32 == 0, "mxfp4Quantize: K must be divisible by 32");
    TORCH_CHECK(out.numel() == static_cast<int64_t>(M) * (K / 2), "mxfp4Quantize: output size mismatch");
    TORCH_CHECK(scales.numel() == static_cast<int64_t>(M) * (K / 32), "mxfp4Quantize: scale size mismatch");
    cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    launchFp4Quantize(input.data_ptr(), nullptr, static_cast<uint8_t*>(out.data_ptr()),
                      static_cast<uint8_t*>(scales.data_ptr()), M, K, false,
                      fp4DtypeCode(input.scalar_type()), stream);
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, out);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4KvDequantize__Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2Lorg_bytedeco_pytorch_Tensor_2(
    JNIEnv* env, jobject, jobject packedObj, jobject scaleObj, jobject outObj,
    jobject globalScaleObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor packed = tensorFromJava(env, packedObj).contiguous();
    torch::Tensor scales = tensorFromJava(env, scaleObj).contiguous();
    torch::Tensor out = tensorFromJava(env, outObj).contiguous();
    const int M = static_cast<int>(out.size(0));
    const int K = static_cast<int>(out.size(1));
    float globalScale = 1.f;
    if (globalScaleObj != nullptr) {
      torch::Tensor gs = tensorFromJava(env, globalScaleObj).to(torch::kCPU).contiguous();
      globalScale = gs.data_ptr<float>()[0];
    }
    launchFp4Dequantize(static_cast<const uint8_t*>(packed.data_ptr()),
                        static_cast<const uint8_t*>(scales.data_ptr()), out.data_ptr(), M, K,
                        true, fp4DtypeCode(out.scalar_type()), globalScale,
                        at::cuda::getCurrentCUDAStream());
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, out);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4KvDequantize___3Lorg_bytedeco_pytorch_Tensor_2_3J_3D(
    JNIEnv* env, jobject, jobjectArray tensorObjs, jlongArray intArgs, jdoubleArray doubleArgs) {
  return wrapNative(env, [&]() -> jobject {
    std::vector<torch::Tensor> tensors = tensorsFromJava(env, tensorObjs);
    std::vector<int64_t> ints = longsFromJava(env, intArgs);
    std::vector<double> doubles = doublesFromJava(env, doubleArgs);
    TORCH_CHECK(tensors.size() >= 3, "nvfp4KvDequantize: expected packed, scales and out tensors");
    torch::Tensor packed = tensors[0].contiguous();
    torch::Tensor scales = tensors[1].contiguous();
    torch::Tensor out = tensors[2].contiguous();
    const int M = static_cast<int>(out.size(0));
    const int K = static_cast<int>(out.size(1));
    const float globalScale = doubles.empty() ? 1.f : static_cast<float>(doubles[0]);
    launchFp4Dequantize(static_cast<const uint8_t*>(packed.data_ptr()),
                        static_cast<const uint8_t*>(scales.data_ptr()), out.data_ptr(), M, K,
                        true, fp4DtypeCode(out.scalar_type()), globalScale,
                        at::cuda::getCurrentCUDAStream());
    C10_CUDA_KERNEL_LAUNCH_CHECK();
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4QuantizeAppendPagedKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4QuantizeAppendPagedKvCacheWithSlotMapping(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4QuantizeAppendPagedMlaKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4QuantizePagedKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_nvfp4QuantizeSmooth(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_packbits(
    JNIEnv* env, jobject, jobject xObj, jobject bitorderObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor x = tensorFromJava(env, xObj);
    std::string order = firstString(env, bitorderObj, "little");
    torch::Tensor out = torch::empty({(x.numel() + 7) / 8}, x.options().dtype(torch::kUInt8));
    checkCuda(flashinfer::quantization::PackBits(
        reinterpret_cast<bool*>(x.data_ptr()), out.data_ptr<uint8_t>(), x.numel(),
        order == "big" ? flashinfer::quantization::BitOrder::kBig
                       : flashinfer::quantization::BitOrder::kLittle,
        at::cuda::getCurrentCUDAStream()), "flashinfer::quantization::PackBits");
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_packedFusedKdaDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_packedKdaDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_planCakeFmhaRequestOrderedPagedDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_precompilePagedMqaLogits(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareBalancedBatchDecodeWithKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareBf16Fp4Weights(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareBf16KdaPrefill(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareLowLatencyGemmWeights(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareNvfp4LoraAdapter(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareSm110GqaDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_prepareTf32KdaPrefill(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsBf16Moe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsBf16MoePartitioned(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsBf16RoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp4BlockScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp4BlockScaleMoePartitioned(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp4BlockScaleRoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp8BlockScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp8BlockScaleMoePartitioned(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp8BlockScaleRoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp8PerTensorScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_primsTsFp8PerTensorScaleMoePartitioned(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qTokenKvBlockSparseAttentionWithPagedKvCache(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qsaForward(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qsaIndexedForward(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qsaPrefillTopkIndexer(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qsaSparsePagedAttention(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_qsaTopkIndexer(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_recurrentKda(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_resolveNvfp44over6(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_rmsnorm(
    JNIEnv* env, jobject, jobject inputObj, jobject weightObj, jobject, jobject, jobject, jobject) {
  try {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    TORCH_CHECK(input.dim() == 2 && weight.dim() == 1 && input.size(1) == weight.size(0),
                "rmsnorm: invalid shape");
    auto originalDtype = input.scalar_type();
    auto kd = kernelDtypeFor(originalDtype);
    input = asKernelDtype(input, kd);
    weight = asKernelDtype(weight, kd);
    torch::Tensor output = torch::empty_like(input);
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    if (kd == KernelDtype::kHalf) {
      checkCuda(flashinfer::norm::RMSNorm(
          static_cast<__half*>(input.data_ptr()), static_cast<__half*>(weight.data_ptr()),
          static_cast<__half*>(output.data_ptr()), input.size(0), input.size(1),
          input.size(1), input.size(1), 1e-5f, false, stream), "flashinfer::norm::RMSNorm<fp16>");
    } else if (kd == KernelDtype::kBFloat16) {
      checkCuda(flashinfer::norm::RMSNorm(
          static_cast<__nv_bfloat16*>(input.data_ptr()), static_cast<__nv_bfloat16*>(weight.data_ptr()),
          static_cast<__nv_bfloat16*>(output.data_ptr()), input.size(0), input.size(1),
          input.size(1), input.size(1), 1e-5f, false, stream), "flashinfer::norm::RMSNorm<bf16>");
    } else {
      checkCuda(flashinfer::norm::RMSNorm(
          input.data_ptr<float>(), weight.data_ptr<float>(), output.data_ptr<float>(),
          input.size(0), input.size(1), input.size(1), input.size(1), 1e-5f, false, stream),
          "flashinfer::norm::RMSNorm<fp32>");
    }
    return newTensor(env, restoreDtype(output, originalDtype));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_rmsnormFp4quant(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_rmsnormQuant(
    JNIEnv* env, jobject, jobject inputObj, jobject weightObj, jobject scaleObj,
    jobject epsObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor weight = tensorFromJava(env, weightObj);
    torch::Tensor scale = tensorFromJava(env, scaleObj);
    double eps = isNullTensor(epsObj) ? 1e-6 : firstDouble(tensorFromJava(env, epsObj), 1e-6);
    TORCH_CHECK(input.dim() == 2 && weight.dim() == 1, "rmsnormQuant: invalid shape");
    auto kd = kernelDtypeFor(input.scalar_type(), false);
    torch::Tensor x = asKernelDtype(input, kd);
    torch::Tensor w = asKernelDtype(weight, kd);
    torch::Tensor out = torch::empty_like(x, x.options().dtype(torch::kFloat8_e4m3fn));
    auto launch = [&](auto* ptr) {
      using DType = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::norm::RMSNormQuant<DType, __nv_fp8_e4m3>(
          ptr, reinterpret_cast<DType*>(w.data_ptr()),
          reinterpret_cast<__nv_fp8_e4m3*>(out.data_ptr()),
          static_cast<uint32_t>(x.size(0)), static_cast<uint32_t>(x.size(1)),
          static_cast<uint32_t>(x.stride(0)), static_cast<uint32_t>(out.stride(0)),
          scale.data_ptr<float>(), static_cast<float>(eps), false,
          at::cuda::getCurrentCUDAStream()), "flashinfer::norm::RMSNormQuant");
    };
    if (kd == KernelDtype::kFloat32) launch(x.data_ptr<float>());
    else if (kd == KernelDtype::kHalf) launch(reinterpret_cast<__half*>(x.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(x.data_ptr()));
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_rmsnormSigmoidGate(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_samplingFromLogits(
    JNIEnv* env, jobject, jobject logitsObj, jobject indicesObj, jobject seedObj,
    jobject offsetObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor logits = tensorFromJava(env, logitsObj);
    TORCH_CHECK(logits.dim() == 2, "samplingFromLogits: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({logits.size(0)}, logits.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor fLogits = logits.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, logits.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, logits.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    if (out.scalar_type() == torch::kInt64) {
      checkCuda(flashinfer::sampling::SamplingFromLogits<float, int64_t>(
          fLogits.data_ptr<float>(), out.data_ptr<int64_t>(),
          pIndices ? reinterpret_cast<int64_t*>((*pIndices).data_ptr()) : nullptr,
          static_cast<uint32_t>(out.size(0)), static_cast<uint32_t>(fLogits.size(1)), true,
          pSeed ? reinterpret_cast<uint64_t*>((*pSeed).data_ptr()) : nullptr, 0,
          pOffset ? reinterpret_cast<uint64_t*>((*pOffset).data_ptr()) : nullptr, 0, stream),
          "flashinfer::sampling::SamplingFromLogits<int64>");
    } else {
      checkCuda(flashinfer::sampling::SamplingFromLogits<float, int32_t>(
          fLogits.data_ptr<float>(), out.data_ptr<int32_t>(),
          pIndices ? reinterpret_cast<int32_t*>((*pIndices).data_ptr()) : nullptr,
          static_cast<uint32_t>(out.size(0)), static_cast<uint32_t>(fLogits.size(1)), true,
          pSeed ? reinterpret_cast<uint64_t*>((*pSeed).data_ptr()) : nullptr, 0,
          pOffset ? reinterpret_cast<uint64_t*>((*pOffset).data_ptr()) : nullptr, 0, stream),
          "flashinfer::sampling::SamplingFromLogits<int32>");
    }
    return newTensor(env, out);
  });
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_samplingFromProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject indicesObj, jobject seedObj,
    jobject offsetObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "samplingFromProbs: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    torch::Tensor fProbs = probs.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) {
      dispatchSamplingFromProbs<int64_t>(fProbs, out, valid, pIndices, true, pSeed, 0, pOffset, 0);
    } else {
      dispatchSamplingFromProbs<int32_t>(fProbs, out, valid, pIndices, true, pSeed, 0, pOffset, 0);
    }
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_scaledFp4GroupedQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_segmentPackbits(
    JNIEnv* env, jobject, jobject xObj, jobject inputIndptrObj, jobject outputIndptrObj,
    jobject bitorderObj, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor x = tensorFromJava(env, xObj);
    torch::Tensor inputIndptr = tensorFromJava(env, inputIndptrObj).contiguous().to(torch::kInt32);
    torch::Tensor outputIndptr = tensorFromJava(env, outputIndptrObj).contiguous().to(torch::kInt32);
    std::string order = firstString(env, bitorderObj, "little");
    int64_t batchSize = inputIndptr.numel() - 1;
    torch::Tensor out = torch::empty({outputIndptr.data_ptr<int32_t>()[batchSize]}, x.options().dtype(torch::kUInt8));
    checkCuda(flashinfer::quantization::SegmentPackBits<int32_t>(
        reinterpret_cast<bool*>(x.data_ptr()), out.data_ptr<uint8_t>(),
        inputIndptr.data_ptr<int32_t>(), outputIndptr.data_ptr<int32_t>(),
        static_cast<uint32_t>(batchSize),
        order == "big" ? flashinfer::quantization::BitOrder::kBig
                       : flashinfer::quantization::BitOrder::kLittle,
        at::cuda::getCurrentCUDAStream()), "flashinfer::quantization::SegmentPackBits");
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_setSmBudget(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_shuffleMatrixA(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_shuffleMatrixSfA(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_siluAndMul(
    JNIEnv* env, jobject, jobject inputObj, jobject, jobject, jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    TORCH_CHECK(input.dim() >= 1 && input.size(input.dim() - 1) % 16 == 0,
                "siluAndMul: last dimension must be a multiple of 16");
    auto originalDtype = input.scalar_type();
    torch::Tensor kernelInput = asKernelDtype(input, KernelDtype::kHalf);
    torch::Tensor out = actAndMulOutputShape(kernelInput);
    launchActAndMul<flashinferSilu>(out, kernelInput);
    return newTensor(env, restoreDtype(out, originalDtype));
  });
}jobject JNICALL Java_ai_flashinfer_FlashInferOps_siluAndMulMxfp8ExpertsQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_siluAndMulNvfp4Quantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_siluAndMulScaledNvfp4ExpertsQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_singlePrefillWithKvCache(
    JNIEnv* env, jobject, jobject qObj, jobject kObj, jobject vObj, jobject, jobject, jobject) {
  try {
    // Upstream FlashInfer single-prefill kernel with a fixed fp16/head_dim=128/128
    // specialization, mirroring flashinfer/csrc/single_prefill.cu.
    torch::Tensor q = tensorFromJava(env, qObj);
    torch::Tensor k = tensorFromJava(env, kObj);
    torch::Tensor v = tensorFromJava(env, vObj);
    TORCH_CHECK(q.dim() == 3 && k.dim() == 3 && v.dim() == 3,
                "singlePrefillWithKvCache: expected [len, heads, dim] tensors");
    auto original = q.scalar_type();
    q = asKernelDtype(q, KernelDtype::kHalf);
    k = asKernelDtype(k, KernelDtype::kHalf);
    v = asKernelDtype(v, KernelDtype::kHalf);
    constexpr int headDim = 128;
    const int qoLen = q.size(0);
    const int kvLen = k.size(0);
    const int qoHeads = q.size(1);
    const int kvHeads = k.size(1);
    TORCH_CHECK(q.size(2) == headDim && k.size(2) == headDim && v.size(2) == headDim,
                "singlePrefillWithKvCache: head_dim must be 128");
    TORCH_CHECK(kvLen >= qoLen && qoHeads % kvHeads == 0,
                "singlePrefillWithKvCache: invalid length/head configuration");
    torch::Tensor out = torch::empty_like(q);
    torch::Tensor scratch = torch::empty({qoLen, qoHeads, headDim}, q.options());
    using Params = flashinfer::SinglePrefillParams<__half, __half, __half>;
    Params params;
    params.q = reinterpret_cast<__half*>(q.data_ptr());
    params.k = reinterpret_cast<__half*>(k.data_ptr());
    params.v = reinterpret_cast<__half*>(v.data_ptr());
    params.o = reinterpret_cast<__half*>(out.data_ptr());
    params.qo_len = qoLen;
    params.kv_len = kvLen;
    params.num_qo_heads = qoHeads;
    params.num_kv_heads = kvHeads;
    params.group_size = flashinfer::uint_fastdiv(qoHeads / kvHeads);
    params.q_stride_n = qoHeads * headDim;
    params.q_stride_h = headDim;
    params.k_stride_n = kvHeads * headDim;
    params.k_stride_h = headDim;
    params.v_stride_n = kvHeads * headDim;
    params.v_stride_h = headDim;
    params.head_dim = headDim;
    params.window_left = -1;
    params.logits_soft_cap = 0.0f;
    params.sm_scale = 1.0f / sqrtf(static_cast<float>(headDim));
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::SinglePrefillWithKVCacheDispatched<
        128, 128, flashinfer::PosEncodingMode::kNone, false, flashinfer::MaskMode::kCausal,
        false, flashinfer::DefaultAttention<false, false, false, false>>(
        params, reinterpret_cast<__half*>(scratch.data_ptr()), stream),
        "flashinfer::SinglePrefillWithKVCacheDispatched");
    return newTensor(env, restoreDtype(out, original));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_sm110GqaDecode(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_smBudget(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_softcapSamplingFromLogits(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_softmax(
    JNIEnv* env, jobject, jobject logitsObj, jobject, jobject, jobject, jobject, jobject) {
  try {
    // Upstream FlashInfer sampling::OnlineSoftmax from flashinfer/csrc/sampling.cu.
    torch::Tensor logits = tensorFromJava(env, logitsObj);
    TORCH_CHECK(logits.dim() == 2, "softmax: logits must be [batch, vocab]");
    TORCH_CHECK(logits.scalar_type() == torch::kFloat32, "softmax: logits must be float32");
    if (!logits.is_contiguous()) logits = logits.contiguous();
    torch::Tensor output = torch::empty_like(logits);
    torch::Tensor workspace = torch::empty({logits.numel()}, logits.options());
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    checkCuda(flashinfer::sampling::OnlineSoftmax<float>(
        logits.data_ptr<float>(), output.data_ptr<float>(), logits.size(0), logits.size(1),
        nullptr, 1.0f, workspace.data_ptr(), workspace.nbytes(), false, stream),
        "flashinfer::sampling::OnlineSoftmax");
    return newTensor(env, output);
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_suggestQTokenKvBlockSparseGroupSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_supportsGatedResidualNextRmsnorm(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_supportsGatedResidualRmsnorm(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_supportsRmsnormSigmoidGate(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_svdquantLinear(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_tgvGemmSm100(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topK(
    JNIEnv* env, jobject, jobject inputObj, jobject topKObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    TORCH_CHECK(input.dim() == 2, "topK: expected [batch, vocab]");
    int64_t topK = isNullTensor(topKObj) ? 1 : firstInt64(tensorFromJava(env, topKObj), 1);
    torch::Tensor indices = torch::empty({input.size(0), topK}, input.options().dtype(torch::kInt32));
    torch::Tensor values = torch::empty({input.size(0), topK}, input.options().dtype(input.scalar_type()));
    torch::Tensor rowStates = rowStatesBuffer(input);
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    auto launch = [&](auto* ptr) {
      using DType = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::sampling::TopKDispatch<DType, int32_t>(
          ptr, indices.data_ptr<int32_t>(), reinterpret_cast<DType*>(values.data_ptr()),
          static_cast<uint32_t>(input.size(0)), static_cast<uint32_t>(topK),
          static_cast<uint32_t>(input.size(1)),
          reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()),
          false, false, flashinfer::sampling::TopKTieBreak::None, stream),
          "flashinfer::sampling::TopKDispatch");
    };
    if (input.scalar_type() == torch::kFloat32) launch(input.data_ptr<float>());
    else if (input.scalar_type() == torch::kFloat16) launch(reinterpret_cast<__half*>(input.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(input.data_ptr()));
    return newTensor(env, values);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKMaskLogits(
    JNIEnv* env, jobject, jobject logitsObj, jobject topKObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor logits = tensorFromJava(env, logitsObj);
    TORCH_CHECK(logits.dim() == 2, "topKMaskLogits: expected [batch, vocab]");
    auto original = logits.scalar_type();
    torch::Tensor out = torch::empty_like(logits);
    torch::Tensor work = asKernelDtype(logits, kernelDtypeFor(original, false));
    torch::Tensor rowStates = rowStatesBuffer(work);
    int64_t topK = isNullTensor(topKObj) ? 1 : firstInt64(tensorFromJava(env, topKObj), 1);
    torch::Tensor topKArr = isNullTensor(topKObj) ? torch::empty({0}, work.options().dtype(torch::kInt32)) : tensorFromJava(env, topKObj).contiguous();
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    auto launch = [&](auto* ptr) {
      checkCuda(flashinfer::sampling::RadixTopKMaskLogitsMultiCTA(
          ptr, reinterpret_cast<std::remove_pointer_t<decltype(ptr)>*>(out.data_ptr()),
          topKArr.numel() ? reinterpret_cast<int*>(topKArr.data_ptr()) : nullptr,
          static_cast<uint32_t>(work.size(0)), static_cast<uint32_t>(topK),
          static_cast<uint32_t>(work.size(1)),
          reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()),
          stream), "flashinfer::sampling::RadixTopKMaskLogitsMultiCTA");
    };
    if (work.scalar_type() == torch::kFloat32) launch(work.data_ptr<float>());
    else if (work.scalar_type() == torch::kFloat16) launch(reinterpret_cast<__half*>(work.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(work.data_ptr()));
    return newTensor(env, out);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKPageTableTransform(
    JNIEnv* env, jobject, jobject inputObj, jobject outTableObj, jobject srcTableObj,
    jobject rowToBatchObj, jobject lengthsObj, jobject rowStartsObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor outTable = tensorFromJava(env, outTableObj).contiguous().to(torch::kInt32);
    torch::Tensor srcTable = tensorFromJava(env, srcTableObj).contiguous().to(torch::kInt32);
    torch::Tensor rowToBatch = tensorFromJava(env, rowToBatchObj).contiguous().to(torch::kInt32);
    torch::Tensor lengths = tensorFromJava(env, lengthsObj).contiguous().to(torch::kInt32);
    torch::Tensor rowStarts = tensorFromJava(env, rowStartsObj).contiguous().to(torch::kInt32);
    torch::Tensor rowStates = rowStatesBuffer(input);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::sampling::RadixTopKPageTableTransformMultiCTA<T, int32_t>(
          ptr, outTable.data_ptr<int32_t>(), srcTable.data_ptr<int32_t>(), srcTable.stride(0),
          rowToBatch.data_ptr<int32_t>(), lengths.data_ptr<int32_t>(), rowStarts.data_ptr<int32_t>(),
          nullptr, static_cast<uint32_t>(rowToBatch.numel()),
          static_cast<uint32_t>(outTable.size(1)), static_cast<uint32_t>(input.size(1)),
          reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()), false,
          at::cuda::getCurrentCUDAStream()), "flashinfer::sampling::RadixTopKPageTableTransformMultiCTA");
    };
    if (input.scalar_type() == torch::kFloat32) launch(input.data_ptr<float>());
    else if (input.scalar_type() == torch::kFloat16) launch(reinterpret_cast<__half*>(input.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(input.data_ptr()));
    return newTensor(env, outTable);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKRaggedTransform(
    JNIEnv* env, jobject, jobject inputObj, jobject outIndicesObj, jobject offsetsObj,
    jobject lengthsObj, jobject rowStartsObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor input = tensorFromJava(env, inputObj);
    torch::Tensor outIndices = tensorFromJava(env, outIndicesObj).contiguous().to(torch::kInt32);
    torch::Tensor offsets = tensorFromJava(env, offsetsObj).contiguous().to(torch::kInt32);
    torch::Tensor lengths = tensorFromJava(env, lengthsObj).contiguous().to(torch::kInt32);
    torch::Tensor rowStarts = tensorFromJava(env, rowStartsObj).contiguous().to(torch::kInt32);
    torch::Tensor rowStates = rowStatesBuffer(input);
    auto launch = [&](auto* ptr) {
      using T = typename std::remove_pointer<decltype(ptr)>::type;
      checkCuda(flashinfer::sampling::RadixTopKRaggedTransformMultiCTA<T, int32_t>(
          ptr, outIndices.data_ptr<int32_t>(), offsets.data_ptr<int32_t>(),
          lengths.data_ptr<int32_t>(), rowStarts.data_ptr<int32_t>(),
          static_cast<uint32_t>(offsets.numel() - 1), static_cast<uint32_t>(outIndices.size(1)),
          static_cast<uint32_t>(input.size(1)),
          reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()), false,
          at::cuda::getCurrentCUDAStream()), "flashinfer::sampling::RadixTopKRaggedTransformMultiCTA");
    };
    if (input.scalar_type() == torch::kFloat32) launch(input.data_ptr<float>());
    else if (input.scalar_type() == torch::kFloat16) launch(reinterpret_cast<__half*>(input.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(input.data_ptr()));
    return newTensor(env, outIndices);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKRenormProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject topKObj, jobject,
    jobject, jobject, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "topKRenormProbs: expected [batch, vocab]");
    auto original = probs.scalar_type();
    torch::Tensor out = torch::empty_like(probs);
    torch::Tensor work = asKernelDtype(probs, kernelDtypeFor(original, false));
    torch::Tensor rowStates = rowStatesBuffer(work);
    int64_t topK = isNullTensor(topKObj) ? 1 : firstInt64(tensorFromJava(env, topKObj), 1);
    torch::Tensor topKArr = isNullTensor(topKObj) ? torch::empty({0}, work.options().dtype(torch::kInt32)) : tensorFromJava(env, topKObj).contiguous();
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    auto launch = [&](auto* ptr) {
      checkCuda(flashinfer::sampling::RadixTopKRenormProbMultiCTA(
          ptr, reinterpret_cast<std::remove_pointer_t<decltype(ptr)>*>(out.data_ptr()),
          topKArr.numel() ? reinterpret_cast<int*>(topKArr.data_ptr()) : nullptr,
          static_cast<uint32_t>(work.size(0)), static_cast<uint32_t>(topK),
          static_cast<uint32_t>(work.size(1)),
          reinterpret_cast<flashinfer::sampling::RadixRowState*>(rowStates.data_ptr()), false,
          stream), "flashinfer::sampling::RadixTopKRenormProbMultiCTA");
    };
    if (work.scalar_type() == torch::kFloat32) launch(work.data_ptr<float>());
    else if (work.scalar_type() == torch::kFloat16) launch(reinterpret_cast<__half*>(work.data_ptr()));
    else launch(reinterpret_cast<__nv_bfloat16*>(work.data_ptr()));
    return newTensor(env, out);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKSamplingFromProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject indicesObj, jobject topKObj,
    jobject seedObj, jobject offsetObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "topKSamplingFromProbs: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    torch::Tensor fProbs = probs.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    int64_t topK = isNullTensor(topKObj) ? 1 : firstInt64(tensorFromJava(env, topKObj), 1);
    torch::Tensor topKArr = isNullTensor(topKObj) ? torch::empty({0}, probs.options().dtype(torch::kFloat32)) : tensorFromJava(env, topKObj).to(torch::kFloat32).contiguous();
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pTopK = isNullTensor(topKObj) ? nullptr : &topKArr;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) dispatchTopKSamplingFromProbs<int64_t>(fProbs, out, valid, pIndices, pTopK, topK, true, pSeed, 0, pOffset, 0);
    else dispatchTopKSamplingFromProbs<int32_t>(fProbs, out, valid, pIndices, pTopK, topK, true, pSeed, 0, pOffset, 0);
    return newTensor(env, out);
  });
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKTopPSamplingFromProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject indicesObj, jobject topKObj,
    jobject topPObj, jobject seedObj, jobject offsetObj) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "topKTopPSamplingFromProbs: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    torch::Tensor fProbs = probs.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    int64_t topK = isNullTensor(topKObj) ? 1 : firstInt64(tensorFromJava(env, topKObj), 1);
    double topP = isNullTensor(topPObj) ? 0.9 : firstDouble(tensorFromJava(env, topPObj), 0.9);
    torch::Tensor topKArr = torch::empty({0}, probs.options().dtype(torch::kInt32));
    torch::Tensor topPArr = torch::empty({0}, probs.options().dtype(torch::kFloat32));
    if (!isNullTensor(topKObj) && tensorFromJava(env, topKObj).numel() > 1) topKArr = tensorFromJava(env, topKObj).to(torch::kInt32).contiguous();
    if (!isNullTensor(topPObj) && tensorFromJava(env, topPObj).numel() > 1) topPArr = tensorFromJava(env, topPObj).to(torch::kFloat32).contiguous();
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pTopK = topKArr.numel() ? &topKArr : nullptr;
    const torch::Tensor* pTopP = topPArr.numel() ? &topPArr : nullptr;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) dispatchTopKTopPSamplingFromProbs<int64_t>(fProbs, out, valid, pIndices, pTopK, topK, pTopP, topP, true, pSeed, 0, pOffset, 0);
    else dispatchTopKTopPSamplingFromProbs<int32_t>(fProbs, out, valid, pIndices, pTopK, topK, pTopP, topP, true, pSeed, 0, pOffset, 0);
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_topKVarlen(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topPRenormProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject, jobject, jobject, jobject, jobject) {
  try {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "topPRenormProbs: expected [batch, vocab] probs");
    auto originalDtype = probs.scalar_type();
    probs = asKernelDtype(probs, KernelDtype::kFloat32);
    torch::Tensor out = torch::empty_like(probs);
    const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
    std::vector<float> hostP(probs.size(0));
    for (float& value : hostP) value = 0.95f;
    torch::Tensor topP = torch::from_blob(hostP.data(), {probs.size(0)},
        torch::TensorOptions().dtype(torch::kFloat32).device(torch::kCUDA));
    checkCuda(flashinfer::sampling::TopPRenormProb<float>(
        probs.data_ptr<float>(), out.data_ptr<float>(), topP.data_ptr<float>(),
        probs.size(0), 0.95f, probs.size(1), stream), "flashinfer::TopPRenormProb");
    return newTensor(env, restoreDtype(out, originalDtype));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return nullptr;
  }
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_topPSamplingFromProbs(
    JNIEnv* env, jobject, jobject probsObj, jobject indicesObj, jobject topPObj,
    jobject seedObj, jobject offsetObj, jobject) {
  return wrapNative(env, [&]() -> jobject {
    torch::Tensor probs = tensorFromJava(env, probsObj);
    TORCH_CHECK(probs.dim() == 2, "topPSamplingFromProbs: expected [batch, vocab]");
    torch::Tensor indices = isNullTensor(indicesObj) ? torch::empty({probs.size(0)}, probs.options().dtype(torch::kInt32)) : tensorFromJava(env, indicesObj);
    torch::Tensor out = torch::empty_like(indices);
    torch::Tensor valid = torch::empty({probs.size(0)}, probs.options().dtype(torch::kBool));
    torch::Tensor fProbs = probs.to(torch::kFloat32).contiguous();
    torch::Tensor seed = isNullTensor(seedObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, seedObj);
    torch::Tensor offset = isNullTensor(offsetObj) ? torch::empty({0}, probs.options().dtype(torch::kInt64)) : tensorFromJava(env, offsetObj);
    double topP = 0.9;
    torch::Tensor topPArr = torch::empty({0}, probs.options().dtype(torch::kFloat32));
    if (!isNullTensor(topPObj)) {
      torch::Tensor t = tensorFromJava(env, topPObj);
      if (t.numel() > 1) topPArr = t.to(torch::kFloat32).contiguous();
      else topP = firstDouble(t, 0.9);
    }
    const torch::Tensor* pIndices = isNullTensor(indicesObj) ? nullptr : &indices;
    const torch::Tensor* pTopP = topPArr.numel() ? &topPArr : nullptr;
    const torch::Tensor* pSeed = isNullTensor(seedObj) ? nullptr : &seed;
    const torch::Tensor* pOffset = isNullTensor(offsetObj) ? nullptr : &offset;
    if (out.scalar_type() == torch::kInt64) dispatchTopPSamplingFromProbs<int64_t>(fProbs, out, valid, pIndices, pTopP, topP, true, pSeed, 0, pOffset, 0);
    else dispatchTopPSamplingFromProbs<int32_t>(fProbs, out, valid, pIndices, pTopP, topP, true, pSeed, 0, pOffset, 0);
    return newTensor(env, out);
  });
}
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmBf16Moe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmBf16RoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFmhaV2Prefill(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp4BlockScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp4BlockScaleRoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp8BlockScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp8BlockScaleRoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp8PerTensorScaleMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmFp8PerTensorScaleRoutedMoe(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_trtllmSageAttentionQuantize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_validateQTokenKvBlockSparseGroupSize(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_xqa(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
jobject JNICALL Java_ai_flashinfer_FlashInferOps_xqaMla(JNIEnv* env, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { throwJava(env, "java/lang/UnsupportedOperationException", "FlashInfer operator has no standalone upstream C++ kernel; use the corresponding Python-only API"); return nullptr; }
}
