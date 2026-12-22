#include "hf_tokenizer.h"

#include <stdexcept>
#include <utility>

#include "tokenizers.h"  // integrations/tokenizers/upstream/tokenizers/include

namespace fi {
namespace qwen {

namespace {

// The generated C header declares most entry points with a non-const handle
// even though the Rust side only reads it, so const methods cast it back.
NbTokenizer* asNb(void* handle) { return static_cast<NbTokenizer*>(handle); }
NbTokenizer* asNb(const void* handle) { return const_cast<NbTokenizer*>(static_cast<const NbTokenizer*>(handle)); }

}  // namespace

HfTokenizer::~HfTokenizer() {
  if (handle_) nb_tokenizer_delete(asNb(handle_));
}

HfTokenizer::HfTokenizer(HfTokenizer&& other) noexcept : handle_(other.handle_) { other.handle_ = nullptr; }

HfTokenizer& HfTokenizer::operator=(HfTokenizer&& other) noexcept {
  if (this != &other) {
    if (handle_) nb_tokenizer_delete(asNb(handle_));
    handle_ = other.handle_;
    other.handle_ = nullptr;
  }
  return *this;
}

HfTokenizer HfTokenizer::fromFile(const std::string& tokenizerJsonPath) {
  HfTokenizer tokenizer;
  NbTokenizer* handle = nb_tokenizer_fromFile(tokenizerJsonPath.c_str());
  if (!handle) throw std::runtime_error("failed to load tokenizer.json: " + tokenizerJsonPath);
  tokenizer.handle_ = handle;
  return tokenizer;
}

std::vector<int32_t> HfTokenizer::encode(const std::string& text, bool addSpecialTokens) const {
  if (!handle_) throw std::runtime_error("HfTokenizer is not loaded");
  NbEncoding* encoding = nb_tokenizer_encodeFast(asNb(handle_), text.c_str(), addSpecialTokens);
  if (!encoding) throw std::runtime_error("tokenizer encode failed");

  int32_t count = 0;
  const uint32_t* ids = nb_encoding_getIds(encoding, &count);
  std::vector<int32_t> out;
  if (ids && count > 0) {
    out.reserve(static_cast<size_t>(count));
    for (int32_t i = 0; i < count; ++i) out.push_back(static_cast<int32_t>(ids[i]));
  }
  nb_encoding_delete(encoding);
  return out;
}

std::string HfTokenizer::decode(const std::vector<int32_t>& ids, bool skipSpecialTokens) const {
  if (!handle_) throw std::runtime_error("HfTokenizer is not loaded");
  std::vector<uint32_t> raw(ids.begin(), ids.end());
  // nb_tokenizer_decode returns a thread-local buffer; copy it right away.
  const char* text =
      nb_tokenizer_decode(asNb(handle_), raw.data(), static_cast<int32_t>(raw.size()), skipSpecialTokens);
  if (!text) throw std::runtime_error("tokenizer decode failed");
  return std::string(text);
}

int64_t HfTokenizer::vocabularySize() const {
  if (!handle_) return 0;
  return nb_tokenizer_getVocabSize(asNb(handle_), true);
}

}  // namespace qwen
}  // namespace fi
