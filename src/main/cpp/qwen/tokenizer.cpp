#include "tokenizer.h"

#include <algorithm>
#include <clocale>
#include <cwctype>
#include <stdexcept>

#include "json.h"

namespace fi {
namespace qwen {

namespace {

struct Codepoint {
  uint32_t cp;
  size_t begin;
  size_t end;
};

std::vector<Codepoint> toCodepoints(const std::string& text) {
  std::vector<Codepoint> out;
  size_t i = 0;
  while (i < text.size()) {
    const unsigned char c = static_cast<unsigned char>(text[i]);
    uint32_t cp = c;
    size_t len = 1;
    if (c >= 0xF0) {
      len = 4;
      cp = c & 0x07u;
    } else if (c >= 0xE0) {
      len = 3;
      cp = c & 0x0Fu;
    } else if (c >= 0xC0) {
      len = 2;
      cp = c & 0x1Fu;
    }
    if (i + len > text.size()) {
      len = 1;
      cp = c;
    }
    for (size_t k = 1; k < len; ++k) {
      const unsigned char cc = static_cast<unsigned char>(text[i + k]);
      if ((cc & 0xC0u) != 0x80u) {
        len = 1;
        cp = c;
        break;
      }
      cp = (cp << 6) | (cc & 0x3Fu);
    }
    out.push_back(Codepoint{cp, i, i + len});
    i += len;
  }
  return out;
}

void appendUtf8(std::string& out, uint32_t cp) {
  if (cp <= 0x7F) {
    out.push_back(static_cast<char>(cp));
  } else if (cp <= 0x7FF) {
    out.push_back(static_cast<char>(0xC0 | (cp >> 6)));
    out.push_back(static_cast<char>(0x80 | (cp & 0x3F)));
  } else if (cp <= 0xFFFF) {
    out.push_back(static_cast<char>(0xE0 | (cp >> 12)));
    out.push_back(static_cast<char>(0x80 | ((cp >> 6) & 0x3F)));
    out.push_back(static_cast<char>(0x80 | (cp & 0x3F)));
  } else {
    out.push_back(static_cast<char>(0xF0 | (cp >> 18)));
    out.push_back(static_cast<char>(0x80 | ((cp >> 12) & 0x3F)));
    out.push_back(static_cast<char>(0x80 | ((cp >> 6) & 0x3F)));
    out.push_back(static_cast<char>(0x80 | (cp & 0x3F)));
  }
}

// Unicode general categories \p{L}, \p{N} and \s, approximated with the C
// library's wide-character tables (locale-aware) plus explicit ranges so that
// CJK text is always classified as letters even without a UTF-8 locale.
bool isSpace(uint32_t cp) {
  return cp == ' ' || cp == '\t' || cp == '\n' || cp == '\r' || cp == '\f' || cp == '\v' ||
         cp == 0x85 || cp == 0xA0 || cp == 0x1680 || (cp >= 0x2000 && cp <= 0x200A) ||
         cp == 0x2028 || cp == 0x2029 || cp == 0x202F || cp == 0x205F || cp == 0x3000;
}

bool isLetter(uint32_t cp) {
  if (cp < 0x80) return (cp >= 'a' && cp <= 'z') || (cp >= 'A' && cp <= 'Z');
  if ((cp >= 0x4E00 && cp <= 0x9FFF) || (cp >= 0x3400 && cp <= 0x4DBF) ||
      (cp >= 0x20000 && cp <= 0x2A6DF) || (cp >= 0xF900 && cp <= 0xFAFF) ||
      (cp >= 0x3040 && cp <= 0x30FF) || (cp >= 0xAC00 && cp <= 0xD7AF) ||
      (cp >= 0x0E00 && cp <= 0x0E7F)) {
    return true;
  }
  if (cp > 0x10FFFF) return false;
  return std::iswalpha(static_cast<wint_t>(cp)) != 0;
}

bool isNumber(uint32_t cp) {
  if (cp < 0x80) return cp >= '0' && cp <= '9';
  if (cp > 0x10FFFF) return false;
  return std::iswdigit(static_cast<wint_t>(cp)) != 0 || (cp >= 0xFF10 && cp <= 0xFF19);
}

bool startsWithAsciiIgnoreCase(const std::string& text, size_t pos, const char* needle) {
  size_t i = 0;
  while (needle[i] != '\0') {
    if (pos + i >= text.size()) return false;
    char a = text[pos + i];
    if (a >= 'A' && a <= 'Z') a = static_cast<char>(a - 'A' + 'a');
    if (a != needle[i]) return false;
    ++i;
  }
  return true;
}

}  // namespace

Tokenizer Tokenizer::fromDirectory(const std::string& modelDir) {
  return fromTokenizerJson(modelDir + "/tokenizer.json");
}

Tokenizer Tokenizer::fromTokenizerJson(const std::string& path) {
  std::setlocale(LC_CTYPE, "");
  const json::Value root = json::parseFile(path);
  Tokenizer t;

  // GPT-2 byte-level alphabet.
  bool printable[256] = {};
  auto mark = [&](int lo, int hi) {
    for (int b = lo; b <= hi; ++b) printable[b] = true;
  };
  mark('!', '~');
  mark(0xA1, 0xAC);
  mark(0xAE, 0xFF);
  int extra = 0;
  for (int b = 0; b < 256; ++b) {
    const uint32_t codepoint = printable[b] ? static_cast<uint32_t>(b) : static_cast<uint32_t>(256 + extra++);
    t.byteToCodepoint_[b] = codepoint;
    t.codepointToByte_[codepoint] = static_cast<uint8_t>(b);
  }

  const json::Value& model = root.at("model");
  if (!model.isObject()) throw std::runtime_error("tokenizer.json has no model object");

  int32_t maxId = -1;
  const json::Value& vocab = model.at("vocab");
  for (const auto& entry : vocab.object) {
    const int32_t id = entry.second.asInt(-1);
    if (id < 0) continue;
    t.tokenToId_[entry.first] = id;
    maxId = std::max(maxId, id);
  }

  const json::Value& merges = model.at("merges");
  int32_t rank = 0;
  if (merges.isArray()) {
    for (const json::Value& merge : merges.array) {
      std::string key;
      if (merge.isArray() && merge.array.size() == 2) {
        key = merge.array[0].asString() + "\x01" + merge.array[1].asString();
      } else if (merge.isString()) {
        const std::string& s = merge.string;
        const size_t space = s.find(' ');
        if (space == std::string::npos) continue;
        key = s.substr(0, space) + "\x01" + s.substr(space + 1);
      } else {
        continue;
      }
      t.mergeRanks_.emplace(key, rank++);
    }
  }

  const json::Value& added = root.at("added_tokens");
  if (added.isArray()) {
    for (const json::Value& token : added.array) {
      const int32_t id = token.at("id").asInt(-1);
      const std::string content = token.at("content").asString();
      if (id < 0 || content.empty()) continue;
      t.tokenToId_.emplace(content, id);
      t.specialTokens_.emplace_back(content, id);
      maxId = std::max(maxId, id);
      if (content == "<|im_start|>") t.imStartId_ = id;
      else if (content == "<|im_end|>") t.imEndId_ = id;
      else if (content == "<|endoftext|>") t.endOfTextId_ = id;
    }
  }
  std::sort(t.specialTokens_.begin(), t.specialTokens_.end(),
            [](const auto& a, const auto& b) { return a.first.size() > b.first.size(); });

  t.idToToken_.reserve(static_cast<size_t>(maxId + 1));
  for (const auto& entry : t.tokenToId_) t.idToToken_[entry.second] = entry.first;
  if (t.endOfTextId_ < 0) t.endOfTextId_ = t.tokenToId_.count("<|endoftext|>") ? t.tokenToId_["<|endoftext|>"] : 0;
  return t;
}

std::vector<Tokenizer::Piece> Tokenizer::preTokenize(const std::string& text) const {
  const std::vector<Codepoint> cps = toCodepoints(text);
  const size_t n = cps.size();
  std::vector<Piece> pieces;
  size_t i = 0;
  auto emit = [&](size_t from, size_t to) {
    if (to > from) pieces.push_back(Piece{cps[from].begin, cps[to - 1].end});
  };
  while (i < n) {
    const uint32_t cp = cps[i].cp;
    // (?i:'s|'t|'re|'ve|'m|'ll|'d)
    if (cp == '\'' && i + 1 < n) {
      const size_t p = cps[i].begin;
      static const char* kContractions[] = {"'s", "'t", "'re", "'ve", "'m", "'ll", "'d"};
      size_t matched = 0;
      for (const char* c : kContractions) {
        if (startsWithAsciiIgnoreCase(text, p, c)) {
          matched = std::string(c).size();
          break;
        }
      }
      if (matched > 0) {
        pieces.push_back(Piece{p, p + matched});
        i += 1;  // the apostrophe
        // consume the remaining ASCII letters of the contraction
        size_t consumed = 1;
        while (consumed < matched && i < n) {
          ++i;
          ++consumed;
        }
        continue;
      }
    }
    // [^\r\n\p{L}\p{N}]?\p{L}+
    {
      size_t j = i;
      if (!isLetter(cp) && cp != '\r' && cp != '\n' && !isNumber(cp)) {
        if (i + 1 < n && isLetter(cps[i + 1].cp)) j = i + 1;
      }
      if (j < n && isLetter(cps[j].cp)) {
        size_t k = j;
        while (k < n && isLetter(cps[k].cp)) ++k;
        emit(i, k);
        i = k;
        continue;
      }
    }
    // \p{N}
    if (isNumber(cp)) {
      emit(i, i + 1);
      ++i;
      continue;
    }
    //  ?[^\s\p{L}\p{N}]+[\r\n]*
    {
      size_t j = i;
      if (cp == ' ' && i + 1 < n) j = i + 1;
      if (j < n) {
        const uint32_t c2 = cps[j].cp;
        if (!isSpace(c2) && !isLetter(c2) && !isNumber(c2)) {
          size_t k = j;
          while (k < n && !isSpace(cps[k].cp) && !isLetter(cps[k].cp) && !isNumber(cps[k].cp)) ++k;
          while (k < n && (cps[k].cp == '\r' || cps[k].cp == '\n')) ++k;
          emit(i, k);
          i = k;
          continue;
        }
      }
    }
    // \s*[\r\n]+
    if (isSpace(cp)) {
      size_t runEnd = i;
      while (runEnd < n && isSpace(cps[runEnd].cp)) ++runEnd;
      size_t lastNewline = runEnd;
      for (size_t k = runEnd; k > i; --k) {
        if (cps[k - 1].cp == '\r' || cps[k - 1].cp == '\n') {
          lastNewline = k;
          break;
        }
      }
      if (lastNewline < runEnd) {
        emit(i, lastNewline);
        i = lastNewline;
        continue;
      }
      // \s+(?!\S)
      size_t take = runEnd;
      if (runEnd < n) take = runEnd > i + 1 ? runEnd - 1 : i;
      if (take > i) {
        emit(i, take);
        i = take;
        continue;
      }
    }
    // Fallback: never observed for well-formed text, but keep progress.
    emit(i, i + 1);
    ++i;
  }
  return pieces;
}

std::vector<int32_t> Tokenizer::bpe(const std::string& piece) const {
  const std::vector<Codepoint> cps = toCodepoints(piece);
  std::vector<std::string> symbols;
  symbols.reserve(cps.size());
  for (const Codepoint& c : cps) symbols.push_back(piece.substr(c.begin, c.end - c.begin));

  while (symbols.size() > 1) {
    int32_t bestRank = INT32_MAX;
    size_t bestIndex = symbols.size();
    for (size_t i = 0; i + 1 < symbols.size(); ++i) {
      auto it = mergeRanks_.find(symbols[i] + "\x01" + symbols[i + 1]);
      if (it != mergeRanks_.end() && it->second < bestRank) {
        bestRank = it->second;
        bestIndex = i;
      }
    }
    if (bestIndex == symbols.size()) break;
    std::vector<std::string> merged;
    merged.reserve(symbols.size());
    for (size_t i = 0; i < symbols.size();) {
      if (i + 1 < symbols.size()) {
        auto it = mergeRanks_.find(symbols[i] + "\x01" + symbols[i + 1]);
        if (it != mergeRanks_.end() && it->second == bestRank) {
          merged.push_back(symbols[i] + symbols[i + 1]);
          i += 2;
          continue;
        }
      }
      merged.push_back(std::move(symbols[i]));
      ++i;
    }
    symbols = std::move(merged);
  }

  std::vector<int32_t> ids;
  ids.reserve(symbols.size());
  for (const std::string& s : symbols) {
    auto it = tokenToId_.find(s);
    if (it != tokenToId_.end()) ids.push_back(it->second);
  }
  return ids;
}

std::vector<int32_t> Tokenizer::encode(const std::string& text) const {
  std::vector<int32_t> ids;
  size_t pos = 0;
  size_t plainStart = 0;
  auto flushPlain = [&](size_t end) {
    if (end <= plainStart) return;
    const std::string chunk = text.substr(plainStart, end - plainStart);
    for (const Piece& piece : preTokenize(chunk)) {
      const std::string raw = chunk.substr(piece.begin, piece.end - piece.begin);
      std::string mapped;
      mapped.reserve(raw.size() * 2);
      for (unsigned char b : raw) appendUtf8(mapped, byteToCodepoint_[b]);
      const std::vector<int32_t> pieceIds = bpe(mapped);
      ids.insert(ids.end(), pieceIds.begin(), pieceIds.end());
    }
  };
  while (pos < text.size()) {
    bool matched = false;
    for (const auto& special : specialTokens_) {
      if (text.compare(pos, special.first.size(), special.first) == 0) {
        flushPlain(pos);
        ids.push_back(special.second);
        pos += special.first.size();
        plainStart = pos;
        matched = true;
        break;
      }
    }
    if (!matched) ++pos;
  }
  flushPlain(text.size());
  return ids;
}

std::string Tokenizer::decode(int32_t id) const {
  auto it = idToToken_.find(id);
  if (it == idToToken_.end()) return std::string();
  std::string out;
  for (const Codepoint& c : toCodepoints(it->second)) {
    auto byte = codepointToByte_.find(c.cp);
    if (byte != codepointToByte_.end()) out.push_back(static_cast<char>(byte->second));
    else out.append(it->second, c.begin, c.end - c.begin);
  }
  return out;
}

std::string Tokenizer::decode(const std::vector<int32_t>& ids) const {
  std::string out;
  for (int32_t id : ids) {
    bool special = false;
    for (const auto& s : specialTokens_) {
      if (s.second == id) {
        special = true;
        break;
      }
    }
    if (!special) out += decode(id);
  }
  return out;
}

int32_t Tokenizer::idForToken(const std::string& token) const {
  auto it = tokenToId_.find(token);
  return it == tokenToId_.end() ? -1 : it->second;
}

std::string Tokenizer::tokenForId(int32_t id) const {
  auto it = idToToken_.find(id);
  return it == idToToken_.end() ? std::string() : it->second;
}

std::string Tokenizer::formatChatPrompt(const std::string& userMessage) const {
  std::string prompt;
  prompt += "<|im_start|>user\n";
  prompt += userMessage;
  prompt += "<|im_end|>\n";
  prompt += "<|im_start|>assistant\n";
  // Qwen3 with thinking disabled (matches the reference template).
  prompt += " thinking\n\n</think>\n\n";
  return prompt;
}

}  // namespace qwen
}  // namespace fi
