#include "qwen_cutlass_alignment.h"
#include <jni.h>
#include <stdexcept>

extern "C" {

JNIEXPORT jdouble JNICALL Java_QwenCutlassAlignment_nativeLmHeadMaxError(
    JNIEnv *env, jclass, jstring modelPath) {
  const char *chars = env->GetStringUTFChars(modelPath, nullptr);
  std::string dir = chars ? chars : "";
  env->ReleaseStringUTFChars(modelPath, chars);
  try {
    return static_cast<jdouble>(fi::qwen::lmHeadLmHeadMaxError(dir));
  } catch (const std::exception &e) {
    jclass cls = env->FindClass("java/lang/RuntimeException");
    if (cls) env->ThrowNew(cls, e.what());
    return -1.0;
  }
}

}  // extern "C"
