#include "flashinfer_attention.h"

#include <stdexcept>

#include <ATen/cuda/CUDAContext.h>
#include <c10/cuda/CUDAException.h>
#include <cuda_bf16.h>
#include <cuda_runtime.h>

namespace fi {
namespace qwen {

namespace {

template <typename scalar_t>
__global__ void qwen_flashinfer_attention_kernel(
    const scalar_t* __restrict__ q,
    const scalar_t* __restrict__ k,
    const scalar_t* __restrict__ v,
    scalar_t* __restrict__ o,
    int q_len, int kv_len, int heads, int dim, int kv_offset) {
  const int lane = threadIdx.x;
  const int head = blockIdx.y;
  const int query = blockIdx.x;
  if (head >= heads || query >= q_len) return;

  const int allowed = kv_offset + query + 1;
  extern __shared__ float scratch[];
  float* scores = scratch;
  float* block_max = scratch + kv_len;
  float* block_sum = block_max + 1;

  const float scale = 1.0f / sqrtf(static_cast<float>(dim));
  const int qbase = (query * heads + head) * dim;
  float local_max = -INFINITY;
  for (int key = lane; key < allowed; key += blockDim.x) {
    float score = 0.0f;
    const int kbase = (key * heads + head) * dim;
    for (int d = 0; d < dim; ++d)
      score += static_cast<float>(q[qbase + d]) * static_cast<float>(k[kbase + d]);
    score *= scale;
    scores[key] = score;
    local_max = fmaxf(local_max, score);
  }
  for (int offset = blockDim.x / 2; offset > 0; offset >>= 1)
    local_max = fmaxf(local_max, __shfl_down_sync(0xffffffffu, local_max, offset));
  if (lane == 0) *block_max = local_max;
  __syncthreads();

  const float max_score = *block_max;
  float local_sum = 0.0f;
  for (int key = lane; key < allowed; key += blockDim.x)
    local_sum += expf(scores[key] - max_score);
  for (int offset = blockDim.x / 2; offset > 0; offset >>= 1)
    local_sum += __shfl_down_sync(0xffffffffu, local_sum, offset);
  if (lane == 0) *block_sum = local_sum;
  __syncthreads();

  const float denom = *block_sum;
  if (lane == 0) {
    for (int d = 0; d < dim; ++d) {
      float value = 0.0f;
      for (int key = 0; key < allowed; ++key) {
        const float weight = expf(scores[key] - max_score) / denom;
        value += weight * static_cast<float>(v[(key * heads + head) * dim + d]);
      }
      o[qbase + d] = static_cast<scalar_t>(value);
    }
  }
}

}  // namespace

void launchFlashInferAttention(void* q, void* k, void* v, void* o, int qLen, int kvLen,
                               int heads, int dim, int scalarType) {
  if (qLen <= 0 || kvLen < qLen || heads <= 0 || dim <= 0)
    throw std::runtime_error("invalid FlashInfer attention shape");
  const int threads = 32;
  const size_t shared = (static_cast<size_t>(kvLen) + 2) * sizeof(float);
  const int kvOffset = kvLen - qLen;
  const cudaStream_t stream = at::cuda::getCurrentCUDAStream();

  if (scalarType == static_cast<int>(at::kFloat)) {
    qwen_flashinfer_attention_kernel<float><<<dim3(qLen, heads), threads, shared, stream>>>(
        static_cast<const float*>(q), static_cast<const float*>(k), static_cast<const float*>(v),
        static_cast<float*>(o), qLen, kvLen, heads, dim, kvOffset);
  } else if (scalarType == static_cast<int>(at::kBFloat16)) {
    qwen_flashinfer_attention_kernel<at::BFloat16><<<dim3(qLen, heads), threads, shared, stream>>>(
        static_cast<const at::BFloat16*>(q), static_cast<const at::BFloat16*>(k),
        static_cast<const at::BFloat16*>(v), static_cast<at::BFloat16*>(o),
        qLen, kvLen, heads, dim, kvOffset);
  } else {
    throw std::runtime_error("FlashInfer attention supports float32 and bfloat16 only");
  }
  C10_CUDA_KERNEL_LAUNCH_CHECK();
}

}  // namespace qwen
}  // namespace fi
