#pragma once

#include <torch/torch.h>

namespace fi {
namespace qwen {

struct FlashInferCounters {
  long long attentionCalls;
  long long cudaLaunches;
  long long cpuFallbacks;
  long long tokens;
};

// Launches the native FlashInfer CUDA attention kernel on device-resident
// [tokens, heads, dim] tensors. scalarType must be at::ScalarType::Float or
// at::ScalarType::BFloat16.
void launchFlashInferAttention(void* q, void* k, void* v, void* o, int qLen, int kvLen,
                               int heads, int dim, int scalarType);

}  // namespace qwen
}  // namespace fi
