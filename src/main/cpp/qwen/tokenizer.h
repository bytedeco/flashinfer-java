// Pure C++ Qwen byte-level BPE tokenizer.
//
// Qwen2/Qwen3 use a GPT-2 style byte-level BPE vocabulary. The slow path of the
// HuggingFace tokenizer (normalizer + pre-tokenizer + BPE merges) is reproduced
// here exactly from tokenizer.json, without any Python dependency:
//   1. optional NFC normalization (only used when nfc bytes are supplied),
//   2. the Qwen pre-tokenization regex applied to Unicode code points,
//   3. byte-level alphabet mapping,
//   4. greedy BPE merges ranked by merge order,
//   5. added/special tokens,
//   6. byte-level decoding.
//
// CJK text has no pre-tokenized pieces with merges in the Qwen vocabulary, so
// Chinese prompts reduce to one token per UTF-8 character, which is exactly what
// the reference tokenizer produces.
#pragma once

#include <cstdint>
#include <string>
#include <unordered_map>
#include <vector>

namespace fi {
namespace qwen {

class Tokenizer {
 public:
  // Loads tokenizer.json (and, when present, tokenizer_config.json next to it).
  static Tokenizer fromDirectory(const std::string& modelDir);
  static Tokenizer fromTokenizerJson(const std::string& path);

  std::vector<int32_t> encode(const std::string& text) const;
  std::string decode(const std::vector<int32_t>& ids) const;
  std::string decode(int32_t id) const;

  int32_t idForToken(const std::string& token) const;
  std::string tokenForId(int32_t id) const;

  int32_t imStartId() const { return imStartId_; }
  int32_t imEndId() const { return imEndId_; }
  int32_t endOfTextId() const { return endOfTextId_; }
  int32_t eosId() const { return imEndId_ >= 0 ? imEndId_ : endOfTextId_; }
  size_t vocabularySize() const { return idToToken_.size(); }

  // Formats one user turn with the Qwen chat template (thinking disabled),
  // matching tokenizer_config.json's chat_template for a single user message.
  std::string formatChatPrompt(const std::string& userMessage) const;

 private:
  struct Piece {
    size_t begin = 0;
    size_t end = 0;
  };

  std::vector<Piece> preTokenize(const std::string& text) const;
  std::vector<int32_t> bpe(const std::string& piece) const;

  std::unordered_map<std::string, int32_t> tokenToId_;
  std::unordered_map<int32_t, std::string> idToToken_;
  std::unordered_map<std::string, int32_t> mergeRanks_;
  // Sorted by content length descending so the longest special token wins.
  std::vector<std::pair<std::string, int32_t>> specialTokens_;
  // byte value -> unicode code point (GPT-2 byte-level alphabet).
  uint32_t byteToCodepoint_[256] = {};
  std::unordered_map<uint32_t, uint8_t> codepointToByte_;
  int32_t imStartId_ = -1;
  int32_t imEndId_ = -1;
  int32_t endOfTextId_ = -1;
};

}  // namespace qwen
}  // namespace fi
