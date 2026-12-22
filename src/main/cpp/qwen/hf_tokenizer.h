// C++ wrapper around the HuggingFace tokenizers C ABI shipped in this repo at
// integrations/tokenizers/upstream/tokenizers (include/tokenizers.h).
//
// It loads a tokenizer.json (e.g. Qwen3-0.6B), encodes UTF-8 text to token ids
// and decodes ids back to UTF-8. The wrapper keeps the external header out of
// this header so callers only need the compile-time include path of their own
// translation unit.
#pragma once

#include <cstdint>
#include <string>
#include <vector>

namespace fi {
namespace qwen {

class HfTokenizer {
 public:
  HfTokenizer() = default;
  ~HfTokenizer();

  HfTokenizer(const HfTokenizer&) = delete;
  HfTokenizer& operator=(const HfTokenizer&) = delete;
  HfTokenizer(HfTokenizer&& other) noexcept;
  HfTokenizer& operator=(HfTokenizer&& other) noexcept;

  // Loads tokenizer.json. Throws std::runtime_error on failure.
  static HfTokenizer fromFile(const std::string& tokenizerJsonPath);

  bool valid() const { return handle_ != nullptr; }

  // Encodes UTF-8 text. addSpecialTokens applies the tokenizer's post-processor
  // (for Qwen3 this adds no BOS, but it is the reference behaviour).
  std::vector<int32_t> encode(const std::string& text, bool addSpecialTokens = true) const;

  // Decodes ids to UTF-8. skipSpecialTokens drops <|im_start|> and friends.
  std::string decode(const std::vector<int32_t>& ids, bool skipSpecialTokens = true) const;

  int64_t vocabularySize() const;

 private:
  void* handle_ = nullptr;  // NbTokenizer*
};

}  // namespace qwen
}  // namespace fi
