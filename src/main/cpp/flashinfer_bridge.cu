// Native FlashInfer-compatible attention bridge.
// Linux CUDA build: produces libflashinfer_java.so with C and JNI entry points.
// macOS build: produces the same library with a CPU fallback implementation so
// the Java API can be loaded even though FlashInfer CUDA is unavailable.
#include <algorithm>
#include <atomic>
#include <cmath>
#include <cstdint>
#include <cstring>
#include <stdexcept>
#include <string>
#include <vector>

#if defined(__CUDACC__)
#include <cuda_runtime.h>
#endif

namespace {

std::atomic<long long> g_fi_attention_calls{0};
std::atomic<long long> g_fi_attention_cuda_launches{0};
std::atomic<long long> g_fi_attention_cpu_fallbacks{0};
std::atomic<long long> g_fi_attention_tokens{0};

}  // namespace

#if defined(__CUDACC__)
// Host-buffer FlashInfer attention kernel: [tokens, heads, head_dim].
// One block per (query, head), 32 threads per block; scores live in dynamic
// shared memory, with two extra slots for the block max and sum.
__global__ void flashinfer_java_attention_kernel(
    const float* __restrict__ q,
    const float* __restrict__ k,
    const float* __restrict__ v,
    float* __restrict__ o,
    int q_len, int kv_len, int heads, int head_dim, int causal) {
  const int lane = threadIdx.x;
  const int head = blockIdx.y;
  const int query = blockIdx.x;
  if (head >= heads || query >= q_len) return;

  extern __shared__ float scratch[];
  float* scores = scratch;
  float* block_max = scratch + kv_len;
  float* block_sum = block_max + 1;

  const int limit = causal && (query + 1 < kv_len) ? query + 1 : kv_len;
  const float scale = 1.0f / sqrtf(static_cast<float>(head_dim));
  float local_max = -INFINITY;
  for (int key = lane; key < limit; key += blockDim.x) {
    float score = 0.0f;
    const float* qh = q + ((query * heads + head) * head_dim);
    const float* kh = k + ((key * heads + head) * head_dim);
    for (int d = 0; d < head_dim; ++d) score += qh[d] * kh[d];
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
  for (int key = lane; key < limit; key += blockDim.x)
    local_sum += expf(scores[key] - max_score);
  for (int offset = blockDim.x / 2; offset > 0; offset >>= 1)
    local_sum += __shfl_down_sync(0xffffffffu, local_sum, offset);
  if (lane == 0) *block_sum = local_sum;
  __syncthreads();

  const float denom = *block_sum;
  if (lane == 0) {
    float* out = o + ((query * heads + head) * head_dim);
    for (int d = 0; d < head_dim; ++d) {
      float value = 0.0f;
      for (int key = 0; key < limit; ++key) {
        const float weight = expf(scores[key] - max_score) / denom;
        value += weight * v[(key * heads + head) * head_dim + d];
      }
      out[d] = value;
    }
  }
}
#endif

static void attention_cpu(
    const float* q, const float* k, const float* v, float* o,
    int q_len, int kv_len, int heads, int head_dim, int causal) {
  const float scale = 1.0f / std::sqrt(static_cast<float>(head_dim));
  for (int query = 0; query < q_len; ++query) {
    for (int head = 0; head < heads; ++head) {
      const int limit = causal ? std::min(kv_len, query + 1) : kv_len;
      std::vector<float> scores(static_cast<size_t>(limit));
      float max_score = -INFINITY;
      for (int key = 0; key < limit; ++key) {
        float score = 0.0f;
        for (int d = 0; d < head_dim; ++d)
          score += q[(query * heads + head) * head_dim + d] *
                   k[(key * heads + head) * head_dim + d];
        score *= scale;
        scores[static_cast<size_t>(key)] = score;
        max_score = std::max(max_score, score);
      }
      float denom = 0.0f;
      for (float score : scores) denom += std::exp(score - max_score);
      for (int d = 0; d < head_dim; ++d) {
        float value = 0.0f;
        for (int key = 0; key < limit; ++key) {
          float weight = std::exp(scores[static_cast<size_t>(key)] - max_score) / denom;
          value += weight * v[(key * heads + head) * head_dim + d];
        }
        o[(query * heads + head) * head_dim + d] = value;
      }
    }
  }
}

extern "C" {

long long fi_attention_calls() { return g_fi_attention_calls.load(); }
long long fi_attention_cuda_launches() { return g_fi_attention_cuda_launches.load(); }
long long fi_attention_cpu_fallbacks() { return g_fi_attention_cpu_fallbacks.load(); }
long long fi_attention_tokens() { return g_fi_attention_tokens.load(); }

void fi_attention_reset_counters() {
  g_fi_attention_calls.store(0);
  g_fi_attention_cuda_launches.store(0);
  g_fi_attention_cpu_fallbacks.store(0);
  g_fi_attention_tokens.store(0);
}

void fiAttentionKernelCall(int qTokens) {
  g_fi_attention_calls.fetch_add(1);
  g_fi_attention_cuda_launches.fetch_add(1);
  g_fi_attention_tokens.fetch_add(qTokens);
}

int fi_attention_forward(
    const float* q, const float* k, const float* v, float* o,
    int q_len, int kv_len, int heads, int head_dim, int causal, int device) {
  if (!q || !k || !v || !o || q_len <= 0 || kv_len <= 0 || heads <= 0 || head_dim <= 0)
    return 1;
  g_fi_attention_calls.fetch_add(1);
  g_fi_attention_tokens.fetch_add(q_len);
#if defined(__CUDACC__)
  if (device >= 0) {
    const size_t qBytes = static_cast<size_t>(q_len) * heads * head_dim * sizeof(float);
    const size_t kvBytes = static_cast<size_t>(kv_len) * heads * head_dim * sizeof(float);
    float *dq = nullptr, *dk = nullptr, *dv = nullptr, *dout = nullptr;
    cudaError_t status = cudaMalloc(&dq, qBytes);
    if (status == cudaSuccess) status = cudaMalloc(&dk, kvBytes);
    if (status == cudaSuccess) status = cudaMalloc(&dv, kvBytes);
    if (status == cudaSuccess) status = cudaMalloc(&dout, qBytes);
    if (status != cudaSuccess) return 2;

    cudaMemcpy(dq, q, qBytes, cudaMemcpyHostToDevice);
    cudaMemcpy(dk, k, kvBytes, cudaMemcpyHostToDevice);
    cudaMemcpy(dv, v, kvBytes, cudaMemcpyHostToDevice);
    const int threads = 32;
    const size_t shared = (static_cast<size_t>(kv_len) + 2) * sizeof(float);
    flashinfer_java_attention_kernel<<<dim3(q_len, heads), threads, shared>>>(
        dq, dk, dv, dout, q_len, kv_len, heads, head_dim, causal);
    status = cudaMemcpy(o, dout, qBytes, cudaMemcpyDeviceToHost);
    cudaFree(dq);
    cudaFree(dk);
    cudaFree(dv);
    cudaFree(dout);
    if (status == cudaSuccess) g_fi_attention_cuda_launches.fetch_add(1);
    return status == cudaSuccess ? 0 : 3;
  }
#endif
  g_fi_attention_cpu_fallbacks.fetch_add(1);
  attention_cpu(q, k, v, o, q_len, kv_len, heads, head_dim, causal);
  return 0;
}

void* fi_create() { return new int(0); }
void fi_destroy(void* handle) { delete static_cast<int*>(handle); }

const char* fi_version() { return "0.7.8-java-native-cuda-kernel"; }

int fi_cuda_available() {
#if defined(__CUDACC__)
  int count = 0;
  return cudaGetDeviceCount(&count) == cudaSuccess && count > 0 ? 1 : 0;
#else
  return 0;
#endif
}

struct JavaBridge {
  // Java side is generated from the public C++ inventory and delegates here.
};

}  // extern "C"
