#include <ATen/cuda/CUDAContext.h>
#include <c10/cuda/CUDAException.h>
#include <cuda_bf16.h>
#include <cuda_fp16.h>
#include <cuda_runtime.h>

// Direct instantiation of FlashInfer's upstream single-decode kernel for the
// public Java shape: fp16, head_dim=128, NHD KV layout, no masking/RoPE.
#include <flashinfer/attention/decode.cuh>
#include <flashinfer/attention/default_decode_params.cuh>
#include <flashinfer/attention/variants.cuh>

namespace {

using DTypeQ = __half;
using DTypeKV = __half;
using DTypeO = __half;
using Variant = flashinfer::DefaultAttention<false, false, false, false>;
using Params = flashinfer::SingleDecodeParams<DTypeQ, DTypeKV, DTypeO>;

}  // namespace

// Called from JNI with addresses of CUDA tensors created by JavaCPP PyTorch.
// scalarType: 0 = float32, 1 = float16, 2 = bfloat16.
extern "C" void fi_single_decode_with_kv_cache(
    void* q, void* k, void* v, void* o,
    int kvLen, int qoHeads, int kvHeads, int headDim, int scalarType) {
  if (!q || !k || !v || !o || kvLen <= 0 || qoHeads <= 0 || kvHeads <= 0 || headDim <= 0 ||
      qoHeads % kvHeads != 0)
    throw std::runtime_error("invalid single decode attention arguments");
  if (scalarType != 1 || headDim != 128)
    throw std::runtime_error("upstream FlashInfer bridge currently supports fp16 head_dim=128");

  Params params;
  params.q = static_cast<DTypeQ*>(q);
  params.k = static_cast<DTypeKV*>(k);
  params.v = static_cast<DTypeKV*>(v);
  params.o = static_cast<DTypeO*>(o);
  params.lse = nullptr;
  params.maybe_alibi_slopes = nullptr;
  params.kv_len = kvLen;
  params.num_qo_heads = qoHeads;
  params.num_kv_heads = kvHeads;
  params.q_stride_n = qoHeads * headDim;
  params.q_stride_h = headDim;
  params.kv_stride_n = kvHeads * headDim;
  params.kv_stride_h = headDim;
  params.window_left = -1;
  params.logits_soft_cap = 0.0f;
  params.sm_scale = 1.0f / sqrtf(static_cast<float>(headDim));
  params.rope_rcp_scale = 0.0f;
  params.rope_rcp_theta = 0.0f;
  params.kv_chunk_size = 0;

  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();
  cudaError_t status = flashinfer::SingleDecodeWithKVCacheDispatched<128,
      flashinfer::PosEncodingMode::kNone, Variant>(params, nullptr, stream);
  if (status != cudaSuccess) throw std::runtime_error(cudaGetErrorString(status));
  C10_CUDA_KERNEL_LAUNCH_CHECK();
}
