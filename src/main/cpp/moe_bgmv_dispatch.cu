// Torch-side dispatch for FlashInfer's BGMV MoE kernels.
//
// The kernels are upstream and unchanged (see moe_bgmv_inst.cu). Upstream wraps
// them in TVM-FFI's TensorView; this replaces only that wrapper with torch
// tensors, keeping the same argument order and the same dtype/dimension checks.

#include <ATen/cuda/CUDAContext.h>
#include <torch/torch.h>

#include <cuda_bf16.h>
#include <cuda_fp16.h>
#include <cuda_runtime.h>
#include <cstdint>

#include "bgmv_moe/moe_bgmv_config.h"
#include "bgmv_moe/moe_bgmv_impl.cuh"

namespace {

inline constexpr uint64_t packU32(uint32_t a, uint32_t b) {
  return (uint64_t(a) << 32) | uint64_t(b);
}

template <typename T, bool PER_PAIR_INPUT>
bool launchShrink(T* Y, const T* X, T** wPtr, const int64_t* sortedTokenIds,
                  const int64_t* expertIds, const int64_t* loraIndices, uint32_t featIn,
                  uint32_t featOut, int64_t numPairs, int64_t numSlices, int64_t numExperts,
                  int64_t numTokens, int64_t loraStride, cudaStream_t stream) {
  switch (packU32(featIn, featOut)) {
#define CASE_SHRINK(in_T, out_T, W_T, narrow, wide)                                          \
  case packU32(wide, narrow):                                                                \
    moe_bgmv_shrink_sliced<wide, narrow, in_T, out_T, W_T, PER_PAIR_INPUT>(                   \
        Y, X, wPtr, sortedTokenIds, expertIds, loraIndices, numPairs, numSlices, numExperts,  \
        numTokens, loraStride, 1.0f, stream);                                                 \
    return true;
    FOR_MOE_ALL_WIDE_NARROW(CASE_SHRINK, T, T, T)
#undef CASE_SHRINK
    default:
      return false;
  }
}

template <typename T, bool FINALIZE>
bool launchExpand(float* Y, const T* X, T** wPtr, const int64_t* sortedTokenIds,
                  const int64_t* expertIds, const int64_t* loraIndices,
                  const float* topkWeights, const int64_t* sliceStartLoc, uint32_t featIn,
                  uint32_t featOut, int64_t numPairs, int64_t numSlices, int64_t numExperts,
                  int64_t totalFeatOut, int64_t numTokens, int64_t loraStride,
                  cudaStream_t stream) {
  switch (packU32(featIn, featOut)) {
#define CASE_EXPAND(in_T, out_T, W_T, narrow, wide)                                          \
  case packU32(narrow, wide):                                                                \
    moe_bgmv_expand_sliced<narrow, wide, in_T, W_T, FINALIZE>(                                \
        Y, X, wPtr, sortedTokenIds, expertIds, loraIndices, topkWeights, sliceStartLoc,       \
        numPairs, numSlices, numExperts, totalFeatOut, static_cast<int32_t>(wide), numTokens,  \
        loraStride, 1.0f, stream);                                                            \
    return true;
    FOR_MOE_ALL_WIDE_NARROW(CASE_EXPAND, T, T, T)
#undef CASE_EXPAND
    default:
      return false;
  }
}

template <typename T>
bool dispatchShrink(torch::Tensor& y, const torch::Tensor& x, torch::Tensor& wPtr,
                    const torch::Tensor& sortedTokenIds, const torch::Tensor& expertIds,
                    const torch::Tensor& loraIndices, int64_t loraStride, bool perPairInput,
                    cudaStream_t stream) {
  const int64_t numSlices = y.size(0);
  const int64_t numPairs = sortedTokenIds.size(0);
  const int64_t numTokens = loraIndices.size(0);
  const uint32_t featIn = static_cast<uint32_t>(x.size(1));
  const uint32_t featOut = static_cast<uint32_t>(y.size(2));
  const int64_t numExperts = wPtr.size(1);
  T** w = reinterpret_cast<T**>(wPtr.data_ptr<int64_t>());
  const auto* sti = sortedTokenIds.data_ptr<int64_t>();
  const auto* ei = expertIds.data_ptr<int64_t>();
  const auto* li = loraIndices.data_ptr<int64_t>();
  if (perPairInput) {
    return launchShrink<T, true>(static_cast<T*>(y.data_ptr()), static_cast<T*>(x.data_ptr()), w,
                                 sti, ei, li, featIn, featOut, numPairs, numSlices, numExperts,
                                 numTokens, loraStride, stream);
  }
  return launchShrink<T, false>(static_cast<T*>(y.data_ptr()), static_cast<T*>(x.data_ptr()), w,
                                sti, ei, li, featIn, featOut, numPairs, numSlices, numExperts,
                                numTokens, loraStride, stream);
}

template <typename T>
bool dispatchExpand(torch::Tensor& y, const torch::Tensor& x, torch::Tensor& wPtr,
                    const torch::Tensor& sortedTokenIds, const torch::Tensor& expertIds,
                    const torch::Tensor& topkWeights, const torch::Tensor& loraIndices,
                    const torch::Tensor& sliceStartLoc, int64_t firstFeatOut,
                    int64_t loraStride, bool finalize, cudaStream_t stream) {
  const int64_t numSlices = x.size(0);
  const int64_t numPairs = sortedTokenIds.size(0);
  const int64_t numTokens = loraIndices.size(0);
  const uint32_t featIn = static_cast<uint32_t>(x.size(2));
  const uint32_t featOut = static_cast<uint32_t>(firstFeatOut);
  const int64_t numExperts = wPtr.size(1);
  const int64_t totalFeatOut = y.size(1);
  T** w = reinterpret_cast<T**>(wPtr.data_ptr<int64_t>());
  const auto* sti = sortedTokenIds.data_ptr<int64_t>();
  const auto* ei = expertIds.data_ptr<int64_t>();
  const auto* li = loraIndices.data_ptr<int64_t>();
  const auto* tw = topkWeights.data_ptr<float>();
  const auto* ssl = sliceStartLoc.data_ptr<int64_t>();
  if (finalize) {
    return launchExpand<T, true>(y.data_ptr<float>(), static_cast<T*>(x.data_ptr()), w, sti, ei, li,
                                 tw, ssl, featIn, featOut, numPairs, numSlices, numExperts,
                                 totalFeatOut, numTokens, loraStride, stream);
  }
  return launchExpand<T, false>(y.data_ptr<float>(), static_cast<T*>(x.data_ptr()), w, sti, ei, li,
                                tw, ssl, featIn, featOut, numPairs, numSlices, numExperts,
                                totalFeatOut, numTokens, loraStride, stream);
}

}  // namespace

// x dtype selects the instantiation; the BGMV sets are compiled for fp16/bf16.
extern "C" bool bgmvMoeShrinkDispatch(torch::Tensor y, torch::Tensor x, torch::Tensor wPtr,
                           torch::Tensor sortedTokenIds, torch::Tensor expertIds,
                           torch::Tensor loraIndices, int64_t loraStride, bool perPairInput) {
  cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  if (x.scalar_type() == torch::kFloat16) {
    return dispatchShrink<half>(y, x, wPtr, sortedTokenIds, expertIds, loraIndices, loraStride,
                                perPairInput, stream);
  }
  return dispatchShrink<__nv_bfloat16>(y, x, wPtr, sortedTokenIds, expertIds, loraIndices,
                                      loraStride, perPairInput, stream);
}

extern "C" bool bgmvMoeExpandDispatch(torch::Tensor y, torch::Tensor x, torch::Tensor wPtr,
                           torch::Tensor sortedTokenIds, torch::Tensor expertIds,
                           torch::Tensor topkWeights, torch::Tensor loraIndices,
                           torch::Tensor sliceStartLoc, int64_t firstFeatOut,
                           int64_t loraStride, bool finalize) {
  cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  if (x.scalar_type() == torch::kFloat16) {
    return dispatchExpand<half>(y, x, wPtr, sortedTokenIds, expertIds, topkWeights, loraIndices,
                                sliceStartLoc, firstFeatOut, loraStride, finalize, stream);
  }
  return dispatchExpand<__nv_bfloat16>(y, x, wPtr, sortedTokenIds, expertIds, topkWeights,
                                      loraIndices, sliceStartLoc, firstFeatOut, loraStride,
                                      finalize, stream);
}
