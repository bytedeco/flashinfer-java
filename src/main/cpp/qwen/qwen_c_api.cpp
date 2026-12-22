// C API implementation: ties the tokenizer and the libtorch Qwen model
// together behind an opaque handle used by the JNI bridge.
#include "qwen_c_api.h"

#include <algorithm>
#include <cstring>
#include <exception>
#include <memory>
#include <mutex>
#include <stdexcept>
#include <string>
#include <vector>

#include "model.h"
#include "tokenizer.h"

struct FiQwen {
  fi::qwen::Tokenizer tokenizer;
  std::unique_ptr<fi::qwen::QwenModel> model;
  std::string lastError;
  std::mutex mutex;
};

namespace {

int copyOut(const std::string& text, char* out, int capacity) {
  const int needed = static_cast<int>(text.size());
  if (!out || capacity <= 0) return -1;
  const int copied = std::min(needed, capacity - 1);
  std::memcpy(out, text.data(), static_cast<size_t>(copied));
  out[copied] = '\0';
  return copied;
}

int copyIds(const std::vector<int32_t>& ids, int32_t* out, int capacity) {
  if (!out || capacity < static_cast<int>(ids.size())) return -1;
  std::memcpy(out, ids.data(), ids.size() * sizeof(int32_t));
  return static_cast<int>(ids.size());
}

}  // namespace

extern "C" {

FiQwen* fi_qwen_load(const char* modelDir, int useCuda, int deviceIndex, int maxSequenceLength,
                     char* error, int errorCapacity) {
  try {
    if (!modelDir) throw std::runtime_error("modelDir is null");
    auto handle = std::make_unique<FiQwen>();
    handle->tokenizer = fi::qwen::Tokenizer::fromDirectory(modelDir);
    handle->model = std::make_unique<fi::qwen::QwenModel>(modelDir, useCuda != 0, deviceIndex, maxSequenceLength);
    return handle.release();
  } catch (const std::exception& e) {
    if (error && errorCapacity > 0) copyOut(e.what(), error, errorCapacity);
    return nullptr;
  }
}

void fi_qwen_free(FiQwen* handle) { delete handle; }

int fi_qwen_on_cuda(FiQwen* handle) {
  if (!handle || !handle->model) return -1;
  return handle->model->deviceDescription().rfind("cuda", 0) == 0 ? 1 : 0;
}

const char* fi_qwen_device(FiQwen* handle) {
  if (!handle || !handle->model) return "unloaded";
  return handle->model->deviceDescription().c_str();
}

int fi_qwen_encode(FiQwen* handle, const char* utf8, int32_t* out, int outCapacity) {
  if (!handle) return -1;
  try {
    std::lock_guard<std::mutex> lock(handle->mutex);
    return copyIds(handle->tokenizer.encode(utf8 ? utf8 : ""), out, outCapacity);
  } catch (const std::exception& e) {
    handle->lastError = e.what();
    return -1;
  }
}

int fi_qwen_chat_encode(FiQwen* handle, const char* utf8, int32_t* out, int outCapacity) {
  if (!handle) return -1;
  try {
    std::lock_guard<std::mutex> lock(handle->mutex);
    const std::string prompt = handle->tokenizer.formatChatPrompt(utf8 ? utf8 : "");
    return copyIds(handle->tokenizer.encode(prompt), out, outCapacity);
  } catch (const std::exception& e) {
    handle->lastError = e.what();
    return -1;
  }
}

int fi_qwen_decode(FiQwen* handle, const int32_t* ids, int count, char* out, int outCapacity) {
  if (!handle || !ids || count < 0) return -1;
  try {
    std::lock_guard<std::mutex> lock(handle->mutex);
    return copyOut(handle->tokenizer.decode(std::vector<int32_t>(ids, ids + count)), out, outCapacity);
  } catch (const std::exception& e) {
    handle->lastError = e.what();
    return -1;
  }
}

int fi_qwen_decode_one(FiQwen* handle, int32_t id, char* out, int outCapacity) {
  if (!handle) return -1;
  return copyOut(handle->tokenizer.decode(id), out, outCapacity);
}

int fi_qwen_generate(FiQwen* handle, const int32_t* prompt, int promptCount, int maxNewTokens,
                     double temperature, int topK, double topP, uint64_t seed,
                     int32_t* out, int outCapacity) {
  if (!handle || !handle->model || !prompt || promptCount <= 0) return -1;
  try {
    std::lock_guard<std::mutex> lock(handle->mutex);
    fi::qwen::GenerateOptions options;
    options.maxNewTokens = maxNewTokens;
    options.temperature = temperature;
    options.topK = topK;
    options.topP = topP;
    options.seed = seed;
    const std::vector<int32_t> generated =
        handle->model->generate(std::vector<int32_t>(prompt, prompt + promptCount), options);
    return copyIds(generated, out, outCapacity);
  } catch (const std::exception& e) {
    handle->lastError = e.what();
    return -1;
  }
}

int fi_qwen_chat(FiQwen* handle, const char* utf8, int maxNewTokens, double temperature,
                 int topK, double topP, uint64_t seed, char* out, int outCapacity) {
  if (!handle || !handle->model) return -1;
  try {
    std::lock_guard<std::mutex> lock(handle->mutex);
    const std::string prompt = handle->tokenizer.formatChatPrompt(utf8 ? utf8 : "");
    const std::vector<int32_t> ids = handle->tokenizer.encode(prompt);
    fi::qwen::GenerateOptions options;
    options.maxNewTokens = maxNewTokens;
    options.temperature = temperature;
    options.topK = topK;
    options.topP = topP;
    options.seed = seed;
    const std::vector<int32_t> generated = handle->model->generate(ids, options);
    return copyOut(handle->tokenizer.decode(generated), out, outCapacity);
  } catch (const std::exception& e) {
    handle->lastError = e.what();
    return -1;
  }
}

const char* fi_qwen_last_error(FiQwen* handle) { return handle ? handle->lastError.c_str() : "null handle"; }

int fi_qwen_vocab_size(FiQwen* handle) {
  return handle ? static_cast<int>(handle->tokenizer.vocabularySize()) : -1;
}

int fi_qwen_eos_id(FiQwen* handle) { return handle ? handle->tokenizer.eosId() : -1; }

void fi_qwen_reset_flashinfer_stats() { fi::qwen::resetFlashInferStats(); }

void fi_qwen_flashinfer_stats(long long* attentionCalls, long long* cudaLaunches,
                              long long* cpuFallbacks, long long* tokens) {
  const fi::qwen::FlashInferStats stats = fi::qwen::flashInferStats();
  if (attentionCalls) *attentionCalls = stats.attentionCalls;
  if (cudaLaunches) *cudaLaunches = stats.cudaLaunches;
  if (cpuFallbacks) *cpuFallbacks = stats.cpuFallbacks;
  if (tokens) *tokens = stats.tokens;
}

}  // extern "C"
