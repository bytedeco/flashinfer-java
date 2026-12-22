// Qwen2/Qwen3 decoder inference in C++ with libtorch (no Python runtime).
//
// Loads config.json plus *.safetensors weights directly, then runs a
// prefill + decode loop with a per-layer KV cache. Weights stay in their stored
// dtype on CUDA (typically bfloat16) and are promoted to float32 on CPU.
#pragma once

#include <cstdint>
#include <memory>
#include <string>
#include <vector>

namespace fi {
namespace qwen {

struct QwenConfig {
  int hiddenSize = 1024;
  int intermediateSize = 3072;
  int numLayers = 28;
  int numHeads = 16;
  int numKvHeads = 8;
  int headDim = 128;
  int vocabSize = 151936;
  double rmsNormEps = 1e-6;
  double ropeTheta = 1000000.0;
  int maxPositionEmbeddings = 40960;
  int eosTokenId = 151645;
  bool tieWordEmbeddings = true;

  static QwenConfig fromFile(const std::string& configPath);
};

struct GenerateOptions {
  int maxNewTokens = 32;
  double temperature = 0.0;  // <= 0 means greedy
  int topK = 0;             // 0 disables
  double topP = 1.0;        // 1.0 disables
  uint64_t seed = 0;
  bool stopAtEos = true;
};

struct FlashInferStats {
  long long attentionCalls;
  long long cudaLaunches;
  long long cpuFallbacks;
  long long tokens;
};

void resetFlashInferStats();
FlashInferStats flashInferStats();

class QwenModel {
 public:
  // Throws std::runtime_error with a readable message when loading fails
  // (missing files, unsupported dtype, CUDA unavailable, ...).
  QwenModel(const std::string& modelDir, bool useCuda, int deviceIndex, int maxSequenceLength);
  ~QwenModel();

  QwenModel(const QwenModel&) = delete;
  QwenModel& operator=(const QwenModel&) = delete;

  // Runs the prompt through the model, then samples up to maxNewTokens tokens.
  // Returns only the newly generated ids (the prompt is not echoed).
  std::vector<int32_t> generate(const std::vector<int32_t>& prompt, const GenerateOptions& options);

  // Full-precision logits of the last prompt position (vocabulary sized).
  std::vector<float> lastLogits(const std::vector<int32_t>& prompt);

  const QwenConfig& config() const;
  std::string deviceDescription() const;

  // Number of prompt tokens processed by the last call (for reports).
  int64_t lastPromptTokens() const;

 private:
  struct Impl;
  std::unique_ptr<Impl> impl_;
};

}  // namespace qwen
}  // namespace fi
