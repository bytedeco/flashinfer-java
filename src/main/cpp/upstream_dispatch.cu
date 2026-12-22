// Direct dispatch into upstream FlashInfer C++ translation units that are
// compiled into this same shared library. Each function here mirrors exactly the
// call the upstream Python layer makes, with the TVM-FFI wrapper replaced by a
// bridge from org.bytedeco.pytorch tensors.
#include <torch/torch.h>
#include <ATen/cuda/CUDAContext.h>

#include <cublasLt.h>

#include <optional>

#include "upstream_tensor_view.h"

namespace fj = flashinfer_java;

// ---------------------------------------------------------------------------
// Upstream entry points (declared in flashinfer/csrc/*.cu).
// ---------------------------------------------------------------------------
// norm.cu
void fused_qk_rmsnorm_rope_run(tvm::ffi::TensorView qkv_in, tvm::ffi::TensorView q_weight,
                              tvm::ffi::TensorView k_weight, tvm::ffi::TensorView q_out,
                              tvm::ffi::TensorView k_out, tvm::ffi::TensorView v_out,
                              int64_t num_tokens, int64_t seq_len, int64_t ppf, int64_t pph,
                              int64_t ppw, int64_t num_frame_channels, int64_t num_height_channels,
                              int64_t num_width_channels, int64_t num_heads_q, int64_t num_heads_k,
                              int64_t num_heads_v, int64_t head_dim, double eps, double base,
                              bool interleave, double factor, double low, double high,
                              double attention_factor, bool is_qk_norm, bool output_fp8,
                              double output_quant_scale, double v_quant_scale);
// page.cu
void append_paged_kv_cache(tvm::ffi::TensorView append_key, tvm::ffi::TensorView append_value,
                           tvm::ffi::TensorView batch_indices, tvm::ffi::TensorView positions,
                           tvm::ffi::TensorView paged_k_cache, tvm::ffi::TensorView paged_v_cache,
                           tvm::ffi::TensorView kv_indices, tvm::ffi::TensorView kv_indptr,
                           tvm::ffi::TensorView kv_last_page_len, int64_t layout);
void append_paged_mla_kv_cache(tvm::ffi::TensorView append_ckv, tvm::ffi::TensorView append_kpe,
                              tvm::ffi::TensorView batch_indices, tvm::ffi::TensorView positions,
                              tvm::ffi::TensorView ckv_cache, tvm::ffi::TensorView kpe_cache,
                              tvm::ffi::TensorView kv_indices, tvm::ffi::TensorView kv_indptr,
                              tvm::ffi::TensorView kv_last_page_len);
// sampling.cu
void top_k_top_p_sampling_from_probs(
    tvm::ffi::TensorView probs, tvm::ffi::TensorView output, tvm::ffi::TensorView valid,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_indices,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_top_k_arr, double top_k_val,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_top_p_arr, double top_p_val, bool deterministic,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_seed_arr, uint64_t seed_val,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_offset_arr, uint64_t offset_val);
// trtllm_sage_quant.cu
void trtllm_sage_attention_quantize(
    tvm::ffi::TensorView q_quant, tvm::ffi::TensorView k_quant, tvm::ffi::TensorView v_quant,
    tvm::ffi::TensorView q_scale, tvm::ffi::TensorView k_scale, tvm::ffi::TensorView v_scale,
    tvm::ffi::TensorView query, tvm::ffi::TensorView key, tvm::ffi::TensorView value,
    tvm::ffi::TensorView cum_seq_lens_q, tvm::ffi::TensorView cum_seq_lens_kv,
    int64_t q_block_size, int64_t k_block_size, int64_t sm_count,
    tvm::ffi::Optional<tvm::ffi::TensorView> maybe_k_mean, bool smooth_k);
// mm_bf16_cublaslt.cu
int64_t mm_bf16_cublaslt_run_with_descriptor(
    tvm::ffi::TensorView mat1, tvm::ffi::TensorView mat2,
    tvm::ffi::Optional<tvm::ffi::TensorView> bias, tvm::ffi::TensorView out,
    tvm::ffi::TensorView workspace_buffer, int64_t cublas_handle,
    tvm::ffi::Optional<tvm::ffi::TensorView> algo_desc);

namespace {

template <typename T>
tvm::ffi::Optional<T> optionalOf(const std::optional<T>& v) {
  return v.has_value() ? tvm::ffi::Optional<T>(v.value()) : tvm::ffi::Optional<T>();
}

}  // namespace

// ---------------------------------------------------------------------------
// Torch-side entry points called from the JNI layer.
// ---------------------------------------------------------------------------
extern "C" bool fusedQkRmsnormRopeDispatch(torch::Tensor qkvIn, torch::Tensor qWeight,
                                           torch::Tensor kWeight, torch::Tensor qOut,
                                           torch::Tensor kOut, torch::Tensor vOut,
                                           int64_t numTokens, int64_t seqLen, int64_t ppf,
                                           int64_t pph, int64_t ppw, int64_t numFrameChannels,
                                           int64_t numHeightChannels, int64_t numWidthChannels,
                                           int64_t numHeadsQ, int64_t numHeadsK, int64_t numHeadsV,
                                           int64_t headDim, double eps, double base, bool interleave,
                                           double factor, double low, double high,
                                           double attentionFactor, bool isQkNorm, bool outputFp8,
                                           double outputQuantScale, double vQuantScale) {
  fused_qk_rmsnorm_rope_run(fj::toTensorView(qkvIn), fj::toTensorView(qWeight),
                            fj::toTensorView(kWeight), fj::toTensorView(qOut),
                            fj::toTensorView(kOut), fj::toTensorView(vOut), numTokens, seqLen, ppf,
                            pph, ppw, numFrameChannels, numHeightChannels, numWidthChannels,
                            numHeadsQ, numHeadsK, numHeadsV, headDim, eps, base, interleave, factor,
                            low, high, attentionFactor, isQkNorm, outputFp8, outputQuantScale,
                            vQuantScale);
  return true;
}

extern "C" bool appendPagedKvCacheDispatch(torch::Tensor appendKey, torch::Tensor appendValue,
                                           torch::Tensor batchIndices, torch::Tensor positions,
                                           torch::Tensor pagedKCache, torch::Tensor pagedVCache,
                                           torch::Tensor kvIndices, torch::Tensor kvIndptr,
                                           torch::Tensor kvLastPageLen, int64_t layout) {
  append_paged_kv_cache(fj::toTensorView(appendKey), fj::toTensorView(appendValue),
                        fj::toTensorView(batchIndices), fj::toTensorView(positions),
                        fj::toTensorView(pagedKCache), fj::toTensorView(pagedVCache),
                        fj::toTensorView(kvIndices), fj::toTensorView(kvIndptr),
                        fj::toTensorView(kvLastPageLen), layout);
  return true;
}

extern "C" bool appendPagedMlaKvCacheDispatch(
    torch::Tensor appendCkv, torch::Tensor appendKpe, torch::Tensor batchIndices,
    torch::Tensor positions, torch::Tensor ckvCache, torch::Tensor kpeCache,
    torch::Tensor kvIndices, torch::Tensor kvIndptr, torch::Tensor kvLastPageLen) {
  append_paged_mla_kv_cache(
      fj::toTensorView(appendCkv), fj::toTensorView(appendKpe), fj::toTensorView(batchIndices),
      fj::toTensorView(positions), fj::toTensorView(ckvCache), fj::toTensorView(kpeCache),
      fj::toTensorView(kvIndices), fj::toTensorView(kvIndptr), fj::toTensorView(kvLastPageLen));
  return true;
}

extern "C" bool topKTopPSamplingFromProbsDispatch(
    torch::Tensor probs, torch::Tensor output, torch::Tensor valid, torch::Tensor indices,
    torch::Tensor topKArr, double topKVal, torch::Tensor topPArr, double topPVal,
    bool deterministic, torch::Tensor seedArr, int64_t seedVal, torch::Tensor offsetArr,
    int64_t offsetVal) {
  auto maybe = [](const torch::Tensor& t) {
    return t.defined() && t.numel() > 0 ? tvm::ffi::Optional<tvm::ffi::TensorView>(fj::toTensorView(t))
                                       : tvm::ffi::Optional<tvm::ffi::TensorView>();
  };
  top_k_top_p_sampling_from_probs(fj::toTensorView(probs), fj::toTensorView(output),
                                  fj::toTensorView(valid), maybe(indices), maybe(topKArr), topKVal,
                                  maybe(topPArr), topPVal, deterministic, maybe(seedArr),
                                  static_cast<uint64_t>(seedVal), maybe(offsetArr),
                                  static_cast<uint64_t>(offsetVal));
  return true;
}

extern "C" bool trtllmSageAttentionQuantizeDispatch(
    torch::Tensor qQuant, torch::Tensor kQuant, torch::Tensor vQuant, torch::Tensor qScale,
    torch::Tensor kScale, torch::Tensor vScale, torch::Tensor query, torch::Tensor key,
    torch::Tensor value, torch::Tensor cumSeqLensQ, torch::Tensor cumSeqLensKv,
    int64_t qBlockSize, int64_t kBlockSize, int64_t smCount, torch::Tensor kMean, bool smoothK) {
  auto maybe = [](const torch::Tensor& t) {
    return t.defined() && t.numel() > 0 ? tvm::ffi::Optional<tvm::ffi::TensorView>(fj::toTensorView(t))
                                       : tvm::ffi::Optional<tvm::ffi::TensorView>();
  };
  trtllm_sage_attention_quantize(
      fj::toTensorView(qQuant), fj::toTensorView(kQuant), fj::toTensorView(vQuant),
      fj::toTensorView(qScale), fj::toTensorView(kScale), fj::toTensorView(vScale),
      fj::toTensorView(query), fj::toTensorView(key), fj::toTensorView(value),
      fj::toTensorView(cumSeqLensQ), fj::toTensorView(cumSeqLensKv), qBlockSize, kBlockSize,
      smCount, maybe(kMean), smoothK);
  return true;
}

extern "C" bool mmBf16Dispatch(torch::Tensor mat1, torch::Tensor mat2, torch::Tensor out,
                               torch::Tensor bias, torch::Tensor workspace,
                               torch::Tensor algoDesc) {
  static cublasLtHandle_t ltHandle = nullptr;
  if (ltHandle == nullptr) {
    TORCH_CHECK(cublasLtCreate(&ltHandle) == CUBLAS_STATUS_SUCCESS, "cublasLtCreate failed");
  }
  auto maybe = [](const torch::Tensor& t) {
    return t.defined() && t.numel() > 0 ? tvm::ffi::Optional<tvm::ffi::TensorView>(fj::toTensorView(t))
                                       : tvm::ffi::Optional<tvm::ffi::TensorView>();
  };
  mm_bf16_cublaslt_run_with_descriptor(fj::toTensorView(mat1), fj::toTensorView(mat2),
                                      maybe(bias), fj::toTensorView(out),
                                      fj::toTensorView(workspace),
                                      reinterpret_cast<int64_t>(ltHandle), maybe(algoDesc));
  return true;
}
