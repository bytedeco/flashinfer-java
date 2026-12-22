#include <jni.h>

#include <torch/torch.h>

#include <chrono>

#include <cstdint>
#include <cstring>
#include <string>
#include <vector>

#include "qwen/qwen_c_api.h"

extern "C" int fi_attention_forward(const float*, const float*, const float*, float*,
                                    int, int, int, int, int, int);
extern "C" const char* fi_version();
extern "C" int fi_cuda_available();
extern "C" void fi_attention_reset_counters();
extern "C" void fiAttentionKernelCall(int qTokens);
extern "C" long long fi_attention_calls();
extern "C" long long fi_attention_cuda_launches();
extern "C" void fi_single_decode_with_kv_cache(
    void* q, void* k, void* v, void* o,
    int kvLen, int qoHeads, int kvHeads, int headDim, int scalarType);
extern "C" void* fi_create();
extern "C" void fi_destroy(void*);

namespace {

std::string toUtf8(JNIEnv* env, jstring text) {
  if (text == nullptr) return std::string();
  const char* chars = env->GetStringUTFChars(text, nullptr);
  std::string result = chars ? chars : "";
  if (chars) env->ReleaseStringUTFChars(text, chars);
  return result;
}

void throwRuntime(JNIEnv* env, const std::string& message) {
  jclass runtime = env->FindClass("java/lang/RuntimeException");
  env->ThrowNew(runtime, message.c_str());
}

}  // namespace

extern "C" {

JNIEXPORT jlong JNICALL Java_ai_flashinfer_FlashInfer_nativeCreate(JNIEnv*, jclass) {
  return reinterpret_cast<jlong>(fi_create());
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInfer_nativeDestroy(JNIEnv*, jclass, jlong handle) {
  fi_destroy(reinterpret_cast<void*>(handle));
}

JNIEXPORT jstring JNICALL Java_ai_flashinfer_FlashInfer_nativeVersion(JNIEnv* env, jclass) {
  return env->NewStringUTF(fi_version());
}

JNIEXPORT jboolean JNICALL Java_ai_flashinfer_FlashInfer_nativeCudaAvailable(JNIEnv*, jclass) {
  return fi_cuda_available() != 0 ? JNI_TRUE : JNI_FALSE;
}

static jlong tensorDataAddress(JNIEnv* env, jobject tensor) {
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
  return address;
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInfer_nativeSingleDecodeWithKvCacheTensor(
    JNIEnv* env, jclass, jobject qObj, jobject kObj, jobject vObj, jobject outObj,
    jint kvLen, jint qoHeads, jint kvHeads, jint headDim) {
  try {
    fi_single_decode_with_kv_cache(
        reinterpret_cast<void*>(tensorDataAddress(env, qObj)),
        reinterpret_cast<void*>(tensorDataAddress(env, kObj)),
        reinterpret_cast<void*>(tensorDataAddress(env, vObj)),
        reinterpret_cast<void*>(tensorDataAddress(env, outObj)),
        kvLen, qoHeads, kvHeads, headDim, 1);
  } catch (const std::exception& e) {
    throwRuntime(env, e.what());
  }
}

JNIEXPORT jlongArray JNICALL Java_ai_flashinfer_FlashInfer_nativeSingleDecodeBenchmark(
    JNIEnv* env, jclass, jint qoHeads, jint headDim, jint kvLen, jint iterations) {
  try {
    if (qoHeads <= 0 || headDim <= 0 || kvLen <= 0 || iterations <= 0)
      throw std::runtime_error("invalid benchmark shape");
    const auto options = torch::TensorOptions().dtype(torch::kFloat16).device(torch::kCUDA);
    torch::Tensor q = torch::randn({qoHeads, headDim}, options);
    torch::Tensor k = torch::randn({kvLen, qoHeads, headDim}, options);
    torch::Tensor v = torch::randn({kvLen, qoHeads, headDim}, options);
    torch::Tensor out = torch::empty({qoHeads, headDim}, options);
    fiAttentionKernelCall(1);
    for (int i = 0; i < iterations; ++i) {
      fi_single_decode_with_kv_cache(
          q.data_ptr(), k.data_ptr(), v.data_ptr(), out.data_ptr(),
          kvLen, qoHeads, qoHeads, headDim, 1);
    }
    jlong values[] = {
        reinterpret_cast<jlong>(out.data_ptr()),
        static_cast<jlong>(q.norm().item<float>() > 0.0f ? 1 : 0),
        static_cast<jlong>(kvLen),
        static_cast<jlong>(qoHeads),
        static_cast<jlong>(headDim),
        static_cast<jlong>(iterations)};
    jlongArray result = env->NewLongArray(6);
    env->SetLongArrayRegion(result, 0, 6, values);
    return result;
  } catch (const std::exception& e) {
    throwRuntime(env, e.what());
    return nullptr;
  }
}


JNIEXPORT jlong JNICALL Java_ai_flashinfer_FlashInfer_nativeAttentionCudaLaunches(JNIEnv*, jclass) {
  return static_cast<jlong>(fi_attention_cuda_launches());
}

JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInfer_nativeResetAttentionCounters(JNIEnv*, jclass) {
  fi_attention_reset_counters();
}

JNIEXPORT jfloatArray JNICALL Java_ai_flashinfer_FlashInfer_nativeAttention(
    JNIEnv* env, jclass, jfloatArray q, jfloatArray k, jfloatArray v,
    jint qLen, jint kvLen, jint numHeads, jint headDim, jboolean causal, jint device) {
  const jsize outputLength = qLen * numHeads * headDim;
  jfloat* qData = env->GetFloatArrayElements(q, nullptr);
  jfloat* kData = env->GetFloatArrayElements(k, nullptr);
  jfloat* vData = env->GetFloatArrayElements(v, nullptr);
  jfloatArray output = env->NewFloatArray(outputLength);
  jfloat* outputData = env->GetFloatArrayElements(output, nullptr);
  const int status = fi_attention_forward(qData, kData, vData, outputData,
      qLen, kvLen, numHeads, headDim, causal == JNI_TRUE ? 1 : 0, device);
  env->ReleaseFloatArrayElements(output, outputData, 0);
  env->ReleaseFloatArrayElements(v, vData, JNI_ABORT);
  env->ReleaseFloatArrayElements(k, kData, JNI_ABORT);
  env->ReleaseFloatArrayElements(q, qData, JNI_ABORT);
  if (status != 0) {
    throwRuntime(env, "native attention failed");
    return nullptr;
  }
  return output;
}

// ---------------------------------------------------------------------------
// Qwen inference bridge (libtorch, no Python runtime).
// Java: ai.flashinfer.QwenModel
// ---------------------------------------------------------------------------

JNIEXPORT jlong JNICALL Java_ai_flashinfer_QwenModel_nativeLoad(
    JNIEnv* env, jclass, jstring modelDir, jboolean useCuda, jint deviceIndex, jint maxSequenceLength) {
  const std::string dir = toUtf8(env, modelDir);
  std::vector<char> error(4096, '\0');
  FiQwen* handle = fi_qwen_load(dir.c_str(), useCuda == JNI_TRUE ? 1 : 0, deviceIndex, maxSequenceLength,
                                error.data(), static_cast<int>(error.size()));
  if (handle == nullptr) {
    throwRuntime(env, std::string("failed to load Qwen model from ") + dir + ": " + error.data());
    return 0;
  }
  return reinterpret_cast<jlong>(handle);
}

JNIEXPORT void JNICALL Java_ai_flashinfer_QwenModel_nativeFree(JNIEnv*, jclass, jlong handle) {
  fi_qwen_free(reinterpret_cast<FiQwen*>(handle));
}

JNIEXPORT jboolean JNICALL Java_ai_flashinfer_QwenModel_nativeOnCuda(JNIEnv*, jclass, jlong handle) {
  return fi_qwen_on_cuda(reinterpret_cast<FiQwen*>(handle)) == 1 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jstring JNICALL Java_ai_flashinfer_QwenModel_nativeDevice(JNIEnv* env, jclass, jlong handle) {
  return env->NewStringUTF(fi_qwen_device(reinterpret_cast<FiQwen*>(handle)));
}

JNIEXPORT jintArray JNICALL Java_ai_flashinfer_QwenModel_nativeEncode(
    JNIEnv* env, jclass, jlong handle, jbyteArray prompt, jboolean chatTemplate) {
  const jsize length = env->GetArrayLength(prompt);
  std::vector<jbyte> bytes(static_cast<size_t>(length) + 1, 0);
  env->GetByteArrayRegion(prompt, 0, length, bytes.data());
  std::vector<int32_t> ids(static_cast<size_t>(length) * 2 + 64);
  const char* text = reinterpret_cast<const char*>(bytes.data());
  int count = chatTemplate == JNI_TRUE
                  ? fi_qwen_chat_encode(reinterpret_cast<FiQwen*>(handle), text, ids.data(),
                                        static_cast<int>(ids.size()))
                  : fi_qwen_encode(reinterpret_cast<FiQwen*>(handle), text, ids.data(),
                                   static_cast<int>(ids.size()));
  if (count < 0) {
    throwRuntime(env, "Qwen tokenizer failed (buffer or handle error)");
    return nullptr;
  }
  jintArray result = env->NewIntArray(count);
  env->SetIntArrayRegion(result, 0, count, reinterpret_cast<const jint*>(ids.data()));
  return result;
}

JNIEXPORT jbyteArray JNICALL Java_ai_flashinfer_QwenModel_nativeDecode(
    JNIEnv* env, jclass, jlong handle, jintArray ids) {
  const jsize count = env->GetArrayLength(ids);
  std::vector<jint> values(static_cast<size_t>(count));
  env->GetIntArrayRegion(ids, 0, count, values.data());
  std::vector<char> text(static_cast<size_t>(count) * 16 + 64, '\0');
  const int written = fi_qwen_decode(reinterpret_cast<FiQwen*>(handle),
                                     reinterpret_cast<const int32_t*>(values.data()), count,
                                     text.data(), static_cast<int>(text.size()));
  if (written < 0) {
    throwRuntime(env, "Qwen decode failed");
    return nullptr;
  }
  jbyteArray result = env->NewByteArray(written);
  env->SetByteArrayRegion(result, 0, written, reinterpret_cast<const jbyte*>(text.data()));
  return result;
}

JNIEXPORT jintArray JNICALL Java_ai_flashinfer_QwenModel_nativeGenerate(
    JNIEnv* env, jclass, jlong handle, jintArray prompt, jint maxNewTokens, jdouble temperature,
    jint topK, jdouble topP, jlong seed) {
  const jsize count = env->GetArrayLength(prompt);
  std::vector<jint> values(static_cast<size_t>(count));
  env->GetIntArrayRegion(prompt, 0, count, values.data());
  std::vector<int32_t> generated(static_cast<size_t>(std::max(0, (int)maxNewTokens)));
  const int written = fi_qwen_generate(
      reinterpret_cast<FiQwen*>(handle), reinterpret_cast<const int32_t*>(values.data()), count,
      maxNewTokens, temperature, topK, topP, static_cast<uint64_t>(seed),
      generated.data(), static_cast<int>(generated.size()));
  if (written < 0) {
    throwRuntime(env, std::string("Qwen generation failed: ") +
                          fi_qwen_last_error(reinterpret_cast<FiQwen*>(handle)));
    return nullptr;
  }
  jintArray result = env->NewIntArray(written);
  env->SetIntArrayRegion(result, 0, written, reinterpret_cast<const jint*>(generated.data()));
  return result;
}

JNIEXPORT jbyteArray JNICALL Java_ai_flashinfer_QwenModel_nativeChat(
    JNIEnv* env, jclass, jlong handle, jbyteArray prompt, jint maxNewTokens, jdouble temperature,
    jint topK, jdouble topP, jlong seed) {
  const jsize length = env->GetArrayLength(prompt);
  std::vector<jbyte> bytes(static_cast<size_t>(length) + 1, 0);
  env->GetByteArrayRegion(prompt, 0, length, bytes.data());
  std::vector<char> answer(static_cast<size_t>(std::max(1, (int)maxNewTokens)) * 32 + 256, '\0');
  const int written = fi_qwen_chat(reinterpret_cast<FiQwen*>(handle),
                                   reinterpret_cast<const char*>(bytes.data()), maxNewTokens,
                                   temperature, topK, topP, static_cast<uint64_t>(seed),
                                   answer.data(), static_cast<int>(answer.size()));
  if (written < 0) {
    throwRuntime(env, std::string("Qwen chat failed: ") +
                          fi_qwen_last_error(reinterpret_cast<FiQwen*>(handle)));
    return nullptr;
  }
  jbyteArray result = env->NewByteArray(written);
  env->SetByteArrayRegion(result, 0, written, reinterpret_cast<const jbyte*>(answer.data()));
  return result;
}

JNIEXPORT jint JNICALL Java_ai_flashinfer_QwenModel_nativeVocabSize(JNIEnv*, jclass, jlong handle) {
  return fi_qwen_vocab_size(reinterpret_cast<FiQwen*>(handle));
}

JNIEXPORT jint JNICALL Java_ai_flashinfer_QwenModel_nativeEosId(JNIEnv*, jclass, jlong handle) {
  return fi_qwen_eos_id(reinterpret_cast<FiQwen*>(handle));
}

JNIEXPORT void JNICALL Java_ai_flashinfer_QwenModel_nativeResetFlashInferStats(JNIEnv*, jclass) {
  fi_qwen_reset_flashinfer_stats();
}

JNIEXPORT jlongArray JNICALL Java_ai_flashinfer_QwenModel_nativeFlashInferStats(JNIEnv* env, jclass) {
  long long values[4] = {0, 0, 0, 0};
  fi_qwen_flashinfer_stats(&values[0], &values[1], &values[2], &values[3]);
  jlongArray result = env->NewLongArray(4);
  env->SetLongArrayRegion(result, 0, 4, reinterpret_cast<const jlong*>(values));
  return result;
}

}  // extern "C"
