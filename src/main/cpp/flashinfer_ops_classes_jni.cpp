#include <jni.h>

// Bridge C ABI (defined in flashinfer_bridge.cu / declared in flashinfer_c.h).
extern "C" {
void* fi_create();
void fi_destroy(void* handle);
const char* fi_version();
int fi_cuda_available();
}

extern "C" {
JNIEXPORT jlong JNICALL Java_ai_flashinfer_FlashInferOps_nativeCreate(JNIEnv*, jclass) {
  return reinterpret_cast<jlong>(fi_create());
}
JNIEXPORT void JNICALL Java_ai_flashinfer_FlashInferOps_nativeDestroy(JNIEnv*, jclass, jlong handle) {
  fi_destroy(reinterpret_cast<void*>(handle));
}
JNIEXPORT jstring JNICALL Java_ai_flashinfer_FlashInferOps_nativeVersion(JNIEnv* env, jclass) {
  return env->NewStringUTF(fi_version());
}
JNIEXPORT jboolean JNICALL Java_ai_flashinfer_FlashInferOps_nativeCudaAvailable(JNIEnv*, jclass) {
  return fi_cuda_available() != 0 ? JNI_TRUE : JNI_FALSE;
}
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyActivationType_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyActivationType_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyB12xMoEWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyB12xMoEWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchAttention_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchAttention_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchAttentionWithAttentionSinkWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchAttentionWithAttentionSinkWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithAttentionSinkWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithAttentionSinkWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithSharedPrefixPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchDecodeWithSharedPrefixPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchMLAPagedAttentionWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchMLAPagedAttentionWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPODWithPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPODWithPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithCausalBidirectionalRangesWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithCausalBidirectionalRangesWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithRaggedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithRaggedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithSharedPrefixPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBatchPrefillWithSharedPrefixPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBlockSparseAttentionWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyBlockSparseAttentionWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCUDAGraphBatchDecodeWithPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCUDAGraphBatchDecodeWithPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCakeFmhaRequestOrderedDecodePlan_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCakeFmhaRequestOrderedDecodePlan_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslBf16MoEWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslBf16MoEWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslMoEWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslMoEWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslMxfp8Mxfp4MoEWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyCuteDslMxfp8Mxfp4MoEWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyDecoAttentionOperands_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyDecoAttentionOperands_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyDecoFP8AttentionRunner_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyDecoFP8AttentionRunner_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyFP8MQATopKWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyFP8MQATopKWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyKDAPrefillPlanCache_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyKDAPrefillPlanCache_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMeasurementPolicy_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMeasurementPolicy_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3Mxfp8PreAttention_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3Mxfp8PreAttention_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3Nvfp4PreAttention_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3Nvfp4PreAttention_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3QkvQuantizePack_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMiniMaxH3QkvQuantizePack_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMultiLevelCascadeAttentionWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyMultiLevelCascadeAttentionWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyNVFP44Over6Config_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyNVFP44Over6Config_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyNVFP44Over6ErrMode_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyNVFP44Over6ErrMode_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyPODWithPagedKVCacheWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyPODWithPagedKVCacheWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyPreparedNvFp4LoraAdapter_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyPreparedNvFp4LoraAdapter_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyQTokenKvBlockSparsePagedTSWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyQTokenKvBlockSparsePagedTSWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRecurrentKDAPrefillWorkspace_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRecurrentKDAPrefillWorkspace_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRecurrentKDAPrefillWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRecurrentKDAPrefillWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyReplayCoverage_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyReplayCoverage_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRoutingMethodType_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyRoutingMethodType_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PySegmentGEMMWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PySegmentGEMMWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PySfLayout_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PySfLayout_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyStaleAdapterError_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyStaleAdapterError_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyTopKTieBreak_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyTopKTieBreak_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyVariableBlockSparseAttentionWrapper_forward(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_ai_flashinfer_generated_PyVariableBlockSparseAttentionWrapper_plan(JNIEnv*, jobject, jobject, jobject, jobject, jobject) { return nullptr; }
}
