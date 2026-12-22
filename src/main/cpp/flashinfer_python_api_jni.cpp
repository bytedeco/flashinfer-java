#include <jni.h>

#include <cstdint>
#include <cstring>
#include <limits>
#include <map>
#include <stdexcept>
#include <string>
#include <vector>

#include <ATen/cuda/CUDAContext.h>
#include <torch/torch.h>

// Real exported JNI entry points for the generated Python API mirror. They are named per API;
// specialized kernels are filled in here as implementations are translated.
#include "flashinfer_ops_jni.h"

extern "C" void fi_single_decode_with_kv_cache(
    void* q, void* k, void* v, void* o,
    int kvLen, int qoHeads, int kvHeads, int headDim, int scalarType);





namespace {

// Create a non-owning CUDA tensor view on top of the device pointer supplied by JavaCPP PyTorch.
torch::Tensor viewTensor(uintptr_t address, torch::ScalarType dtype,
                         std::initializer_list<int64_t> sizes) {
  if (address == 0) throw std::runtime_error("null tensor pointer");
  return torch::from_blob(reinterpret_cast<void*>(address), sizes,
                          torch::TensorOptions().dtype(dtype).device(torch::kCUDA));
}

torch::ScalarType torchScalarType(int type) {
  switch (type) {
    case 0: return torch::kFloat32;
    case 1: return torch::kFloat16;
    case 2: return torch::kBFloat16;
    default: throw std::runtime_error("unsupported scalar type");
  }
}

void copyTo(torch::Tensor src, uintptr_t dst) {
  torch::Tensor target = torch::from_blob(reinterpret_cast<void*>(dst), src.sizes(),
      torch::TensorOptions().dtype(src.dtype()).device(torch::kCUDA));
  target.copy_(src);
}

}  // namespace

namespace {

struct ApiSpec {
  std::string java_name;
  bool implemented;
};

const std::map<std::string, ApiSpec>& apiSpecs() {
  static const std::map<std::string, ApiSpec> specs = {
#include "java_api_map_init.inc"
  };
  return specs;
}

void throwJava(JNIEnv* env, const char* type, const std::string& message) {
  jclass cls = env->FindClass(type);
  if (cls != nullptr) env->ThrowNew(cls, message.c_str());
}

bool requireApi(JNIEnv* env, const std::string& name, ApiSpec* spec) {
  const auto& specs = apiSpecs();
  auto it = specs.find(name);
  if (it == specs.end()) {
    throwJava(env, "java/lang/IllegalArgumentException", "unknown FlashInfer API: " + name);
    return false;
  }
  *spec = it->second;
  if (!spec->implemented) {
    throwJava(env, "java/lang/UnsupportedOperationException",
              "FlashInfer Python API " + name + " is declared but its native C++/CUDA translation is not linked in this build");
    return false;
  }
  return true;
}

void dispatchImpl(JNIEnv* env, const std::string& name,
                  const uintptr_t* addresses, size_t count) {
  ApiSpec spec;
  if (!requireApi(env, name, &spec)) return;
  // Real kernels are linked here by name as C ABI symbols. The generic path
  // intentionally has no CPU fallback: declared-but-untranslated APIs surface
  // as UnsupportedOperationException from requireApi().
  (void)addresses;
  (void)count;
  if (name == "single_decode_with_kv_cache") {
    // Single decode is invoked through the dedicated C/JNI entry point so it
    // can carry shape and dtype metadata.
  }
}

}  // namespace

extern "C" {

JNIEXPORT jlong JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCreate(JNIEnv*, jclass) {
  return 1;
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeDestroy(JNIEnv*, jclass, jlong) {}

JNIEXPORT jint JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeImplementation(
    JNIEnv* env, jclass, jstring jname) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  auto it = apiSpecs().find(name);
  if (it == apiSpecs().end()) return 0;
  return it->second.implemented ? 1 : 0;
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall0(
    JNIEnv* env, jclass, jlong, jstring jname) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, nullptr, 0);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall1(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 1);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall2(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a, jlong b) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a), static_cast<uintptr_t>(b)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 2);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall3(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a, jlong b, jlong c) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a), static_cast<uintptr_t>(b), static_cast<uintptr_t>(c)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 3);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall4(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a, jlong b, jlong c, jlong d) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a), static_cast<uintptr_t>(b), static_cast<uintptr_t>(c), static_cast<uintptr_t>(d)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 4);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall5(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a, jlong b, jlong c, jlong d, jlong e) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a), static_cast<uintptr_t>(b), static_cast<uintptr_t>(c), static_cast<uintptr_t>(d), static_cast<uintptr_t>(e)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 5);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeCall6(
    JNIEnv* env, jclass, jlong, jstring jname, jlong a, jlong b, jlong c, jlong d, jlong e, jlong f) {
  uintptr_t addresses[] = {static_cast<uintptr_t>(a), static_cast<uintptr_t>(b), static_cast<uintptr_t>(c), static_cast<uintptr_t>(d), static_cast<uintptr_t>(e), static_cast<uintptr_t>(f)};
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  dispatchImpl(env, name, addresses, 6);
}



JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativePrefill(
    JNIEnv* env, jclass, jlong, jlong q, jlong k, jlong v, jlong output,
    jint qLen, jint kvLen, jint qoHeads, jint kvHeads, jint headDim,
    jint scalarType, jint causal) {
  try {
    if (qLen <= 0 || kvLen <= 0 || qoHeads <= 0 || kvHeads <= 0 || headDim <= 0 ||
        qoHeads % kvHeads != 0) throw std::runtime_error("invalid prefill shape");
    auto dtype = torchScalarType(scalarType);
    torch::Tensor qt = viewTensor(static_cast<uintptr_t>(q), dtype, {qLen, qoHeads, headDim}).to(torch::kFloat32);
    torch::Tensor kt = viewTensor(static_cast<uintptr_t>(k), dtype, {kvLen, kvHeads, headDim}).to(torch::kFloat32);
    torch::Tensor vt = viewTensor(static_cast<uintptr_t>(v), dtype, {kvLen, kvHeads, headDim}).to(torch::kFloat32);
    int group = qoHeads / kvHeads;
    torch::Tensor ke = kt.repeat_interleave(group, 1);
    torch::Tensor ve = vt.repeat_interleave(group, 1);
    torch::Tensor scores = torch::matmul(qt.permute({1, 0, 2}), ke.permute({1, 2, 0}))
        / std::sqrt(static_cast<double>(headDim));
    if (causal) {
      auto mask = torch::ones({qLen, kvLen}, torch::kBool).triu(1).to(torch::kCUDA);
      scores.masked_fill_(mask, -std::numeric_limits<float>::infinity());
    }
    torch::Tensor probs = scores.softmax(-1, scores.scalar_type());
    torch::Tensor out = torch::matmul(probs, ve.permute({1, 0, 2})).permute({1, 0, 2}).contiguous();
    copyTo(out.to(dtype), static_cast<uintptr_t>(output));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
  }
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeSoftmax(
    JNIEnv* env, jclass, jlong handle, jstring jname, jlong input, jlong output,
    jint rows, jint cols, jint scalarType, jdouble temperature) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  try {
    ApiSpec spec;
    if (!requireApi(env, name, &spec)) return;
    if (rows <= 0 || cols <= 0) throw std::runtime_error("invalid softmax shape");
    torch::Tensor x = viewTensor(static_cast<uintptr_t>(input), torchScalarType(scalarType), {rows, cols});
    torch::Tensor scaled = temperature > 0 ? x / static_cast<double>(temperature) : x;
    torch::Tensor y = name == "log_softmax"
        ? scaled.log_softmax(/*dim=*/1, scaled.scalar_type())
        : scaled.softmax(/*dim=*/1, scaled.scalar_type());
    copyTo(y, static_cast<uintptr_t>(output));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
  }
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeNorm(
    JNIEnv* env, jclass, jlong handle, jstring jname, jlong input, jlong weight, jlong output,
    jlong extra, jint rows, jint cols, jint scalarType, jdouble eps) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  try {
    ApiSpec spec;
    if (!requireApi(env, name, &spec)) return;
    if (rows <= 0 || cols <= 0) throw std::runtime_error("invalid norm shape");
    auto dtype = torchScalarType(scalarType);
    torch::Tensor x = viewTensor(static_cast<uintptr_t>(input), dtype, {rows, cols});
    torch::Tensor w = viewTensor(static_cast<uintptr_t>(weight), torch::kFloat32, {cols});
    torch::Tensor xf = x.to(torch::kFloat32);
    torch::Tensor result;
    if (name == "layernorm") {
      torch::Tensor beta = viewTensor(static_cast<uintptr_t>(extra), torch::kFloat32, {cols});
      torch::Tensor mean = xf.mean(1, true);
      torch::Tensor var = xf.var(1, true, /*correction=*/0);
      result = ((xf - mean) * torch::rsqrt(var + eps) * w + beta);
    } else {
      result = xf * torch::rsqrt(xf.pow(2).mean(1, true) + eps) * w;
      if (name == "fused_add_rmsnorm") {
        torch::Tensor residual = viewTensor(static_cast<uintptr_t>(extra), dtype, {rows, cols});
        residual.add_(result.to(dtype));
      }
    }
    copyTo(result.to(dtype), static_cast<uintptr_t>(output));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
  }
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeActivation(
    JNIEnv* env, jclass, jlong handle, jstring jname, jlong input, jlong output,
    jint rows, jint cols, jint scalarType) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  try {
    ApiSpec spec;
    if (!requireApi(env, name, &spec)) return;
    if (rows <= 0 || cols <= 0) throw std::runtime_error("invalid activation shape");
    auto dtype = torchScalarType(scalarType);
    torch::Tensor x = viewTensor(static_cast<uintptr_t>(input), dtype, {rows, cols * 2});
    torch::Tensor a = x.slice(1, 0, cols).to(torch::kFloat32);
    torch::Tensor b = x.slice(1, cols, cols * 2).to(torch::kFloat32);
    torch::Tensor y;
    if (name == "silu_and_mul") y = (a * torch::sigmoid(a)) * b;
    else if (name == "gelu_and_mul") y = torch::gelu(a) * b;
    else if (name == "gelu_tanh_and_mul") y = torch::gelu(a, "tanh") * b;
    else throw std::runtime_error("unknown activation kernel");
    copyTo(y.to(dtype), static_cast<uintptr_t>(output));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
  }
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeMerge(
    JNIEnv* env, jclass, jlong handle, jstring jname, jlong va, jlong sa, jlong vb, jlong sb,
    jlong vo, jlong so, jint rows, jint headDim, jint scalarType) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  try {
    ApiSpec spec;
    if (!requireApi(env, name, &spec)) return;
    if (rows <= 0 || headDim <= 0) throw std::runtime_error("invalid merge shape");
    auto dtype = torchScalarType(scalarType);
    torch::Tensor vaT = viewTensor(static_cast<uintptr_t>(va), dtype, {rows, headDim}).to(torch::kFloat32);
    torch::Tensor saT = viewTensor(static_cast<uintptr_t>(sa), torch::kFloat32, {rows});
    torch::Tensor vbT = viewTensor(static_cast<uintptr_t>(vb), dtype, {rows, headDim}).to(torch::kFloat32);
    torch::Tensor sbT = viewTensor(static_cast<uintptr_t>(sb), torch::kFloat32, {rows});
    torch::Tensor m = torch::maximum(saT, sbT);
    torch::Tensor wa = torch::exp(saT - m);
    torch::Tensor wb = torch::exp(sbT - m);
    torch::Tensor vOut = (vaT * wa.unsqueeze(1) + vbT * wb.unsqueeze(1)) / (wa + wb).unsqueeze(1);
    torch::Tensor sOut = m + torch::log(wa + wb);
    copyTo(vOut.to(dtype), static_cast<uintptr_t>(vo));
    copyTo(sOut, static_cast<uintptr_t>(so));
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
  }
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferPythonApi_nativeDispatch(
    JNIEnv* env, jclass, jlong, jstring jname, jlongArray jaddresses) {
  const char* chars = jname ? env->GetStringUTFChars(jname, nullptr) : nullptr;
  std::string name = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(jname, chars);
  std::vector<uintptr_t> addresses;
  if (jaddresses != nullptr) {
    jsize count = env->GetArrayLength(jaddresses);
    std::vector<jlong> values(static_cast<size_t>(count));
    env->GetLongArrayRegion(jaddresses, 0, count, values.data());
    for (jlong value : values) addresses.push_back(static_cast<uintptr_t>(value));
  }
  dispatchImpl(env, name, addresses.data(), addresses.size());
}

JNIEXPORT jobject JNICALL Java_ai_flashinfer_FlashInferOps_singleDecodeWithKvCache(
    JNIEnv*, jobject, jobject, jobject, jobject, jobject, jobject, jobject) { return nullptr; }


JNIEXPORT jlong JNICALL Java_ai_flashinfer_FlashInferOps_singleDecodeWithKvCacheTensor(
    JNIEnv* env, jobject, jlong qAddr, jlong kAddr, jlong vAddr,
    jint kvLen, jint qoHeads, jint kvHeads, jint headDim, jint scalarType, jint iterations) {
  try {
    if (qoHeads <= 0 || kvHeads <= 0 || headDim <= 0 || kvLen <= 0 || iterations <= 0 ||
        qoHeads % kvHeads != 0) throw std::runtime_error("invalid decode benchmark arguments");
    torch::ScalarType dtype = torchScalarType(scalarType);
    torch::Tensor q = viewTensor(static_cast<uintptr_t>(qAddr), dtype, {qoHeads, headDim});
    torch::Tensor k = viewTensor(static_cast<uintptr_t>(kAddr), dtype, {kvLen, kvHeads, headDim});
    torch::Tensor v = viewTensor(static_cast<uintptr_t>(vAddr), dtype, {kvLen, kvHeads, headDim});
    torch::Tensor out = torch::empty({qoHeads, headDim}, q.options());
    for (int i = 0; i < iterations; ++i) {
      fi_single_decode_with_kv_cache(
          q.data_ptr(), k.data_ptr(), v.data_ptr(), out.data_ptr(),
          kvLen, qoHeads, kvHeads, headDim, scalarType);
    }
    return reinterpret_cast<jlong>(out.data_ptr());
  } catch (const std::exception& e) {
    throwJava(env, "java/lang/RuntimeException", e.what());
    return 0;
  }
}

}
