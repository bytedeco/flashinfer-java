// Flat C API for the Qwen inference path, consumed by the JNI layer.
// All handles are opaque; strings returned by getters are owned by the handle
// and valid until the next call or fi_qwen_free.
#pragma once

#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct FiQwen FiQwen;

// Loads model + tokenizer from modelDir. useCuda=1 attempts CUDA (falls back to
// CPU when libtorch was built without it). Returns NULL on failure and fills
// error (if non-NULL) with a UTF-8 message.
FiQwen* fi_qwen_load(const char* modelDir, int useCuda, int deviceIndex, int maxSequenceLength,
                     char* error, int errorCapacity);

void fi_qwen_free(FiQwen* handle);

// 1 when the loaded model runs on CUDA, 0 on CPU, -1 for an invalid handle.
int fi_qwen_on_cuda(FiQwen* handle);

// Human readable device description ("cuda:0 (NVIDIA ...)" or "cpu").
const char* fi_qwen_device(FiQwen* handle);

// Tokenizes a UTF-8 prompt (assumed NFC) into token ids. Returns the count, or
// -1 on error; ids are written into out (capacity must be >= returned count).
int fi_qwen_encode(FiQwen* handle, const char* utf8, int32_t* out, int outCapacity);

// Formats a single user message with the Qwen chat template and tokenizes it.
int fi_qwen_chat_encode(FiQwen* handle, const char* utf8, int32_t* out, int outCapacity);

// Decodes ids to UTF-8 (special tokens are skipped). Returns bytes written, or
// -1 on error. Always NUL terminates when capacity > 0.
int fi_qwen_decode(FiQwen* handle, const int32_t* ids, int count, char* out, int outCapacity);

// Decodes a single id (including special tokens). Returns bytes written or -1.
int fi_qwen_decode_one(FiQwen* handle, int32_t id, char* out, int outCapacity);

// Generates up to maxNewTokens ids after the prompt. greedy=1 or temperature<=0
// selects greedy decoding; otherwise topK/topP sampling with the given seed.
// Returns the number of generated ids or -1 on error.
int fi_qwen_generate(FiQwen* handle, const int32_t* prompt, int promptCount, int maxNewTokens,
                     double temperature, int topK, double topP, uint64_t seed,
                     int32_t* out, int outCapacity);

// Chat helper: formats utf8 as a chat turn, generates, and writes the decoded
// answer text (without special tokens) into out. Returns bytes written or -1.
int fi_qwen_chat(FiQwen* handle, const char* utf8, int maxNewTokens, double temperature,
                 int topK, double topP, uint64_t seed, char* out, int outCapacity);

// Last error message for the handle (never NULL for a valid handle).
const char* fi_qwen_last_error(FiQwen* handle);

// Vocabulary size and the id of <|im_end|> (for stop handling in Java).
int fi_qwen_vocab_size(FiQwen* handle);
int fi_qwen_eos_id(FiQwen* handle);

// Native FlashInfer CUDA kernel counters for the Qwen attention path.
void fi_qwen_reset_flashinfer_stats();
void fi_qwen_flashinfer_stats(long long* attentionCalls, long long* cudaLaunches,
                              long long* cpuFallbacks, long long* tokens);

#ifdef __cplusplus
}
#endif
