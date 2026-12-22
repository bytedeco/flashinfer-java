#include "json.h"

#include <cctype>
#include <fstream>
#include <sstream>
#include <stdexcept>

namespace fi {
namespace json {

namespace {
const Value kNullValue;

class Parser {
 public:
  explicit Parser(const std::string& text) : text_(text) {}

  Value parseDocument() {
    skipWhitespace();
    Value value = parseValue();
    skipWhitespace();
    if (pos_ != text_.size()) fail("trailing characters after JSON document");
    return value;
  }

 private:
  const std::string& text_;
  size_t pos_ = 0;

  [[noreturn]] void fail(const std::string& message) const {
    throw std::runtime_error("JSON parse error at offset " + std::to_string(pos_) + ": " + message);
  }

  void skipWhitespace() {
    while (pos_ < text_.size() &&
           (text_[pos_] == ' ' || text_[pos_] == '\t' || text_[pos_] == '\n' || text_[pos_] == '\r')) {
      ++pos_;
    }
  }

  char peek() const {
    return pos_ < text_.size() ? text_[pos_] : '\0';
  }

  bool consumeLiteral(const char* literal) {
    size_t i = 0;
    while (literal[i] != '\0') {
      if (pos_ + i >= text_.size() || text_[pos_ + i] != literal[i]) return false;
      ++i;
    }
    pos_ += i;
    return true;
  }

  Value parseValue() {
    if (pos_ >= text_.size()) fail("unexpected end of input");
    const char c = text_[pos_];
    if (c == '{') return parseObject();
    if (c == '[') return parseArray();
    if (c == '"') {
      Value v;
      v.type = Value::Type::String;
      v.string = parseString();
      return v;
    }
    if (consumeLiteral("true")) {
      Value v;
      v.type = Value::Type::Bool;
      v.boolean = true;
      return v;
    }
    if (consumeLiteral("false")) {
      Value v;
      v.type = Value::Type::Bool;
      v.boolean = false;
      return v;
    }
    if (consumeLiteral("null")) return Value();
    if (c == '-' || std::isdigit(static_cast<unsigned char>(c))) return parseNumber();
    fail("unexpected character");
  }

  Value parseObject() {
    Value v;
    v.type = Value::Type::Object;
    ++pos_;  // '{'
    skipWhitespace();
    if (peek() == '}') {
      ++pos_;
      return v;
    }
    while (true) {
      skipWhitespace();
      if (peek() != '"') fail("expected string key");
      std::string key = parseString();
      skipWhitespace();
      if (peek() != ':') fail("expected ':'");
      ++pos_;
      skipWhitespace();
      v.object[key] = parseValue();
      skipWhitespace();
      if (peek() == ',') {
        ++pos_;
        continue;
      }
      if (peek() == '}') {
        ++pos_;
        return v;
      }
      fail("expected ',' or '}'");
    }
  }

  Value parseArray() {
    Value v;
    v.type = Value::Type::Array;
    ++pos_;  // '['
    skipWhitespace();
    if (peek() == ']') {
      ++pos_;
      return v;
    }
    while (true) {
      skipWhitespace();
      v.array.push_back(parseValue());
      skipWhitespace();
      if (peek() == ',') {
        ++pos_;
        continue;
      }
      if (peek() == ']') {
        ++pos_;
        return v;
      }
      fail("expected ',' or ']'");
    }
  }

  static void appendUtf8(std::string& out, uint32_t cp) {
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

  uint32_t parseHex4() {
    if (pos_ + 4 > text_.size()) fail("truncated \\u escape");
    uint32_t value = 0;
    for (int i = 0; i < 4; ++i) {
      const char c = text_[pos_++];
      value <<= 4;
      if (c >= '0' && c <= '9') value |= static_cast<uint32_t>(c - '0');
      else if (c >= 'a' && c <= 'f') value |= static_cast<uint32_t>(c - 'a' + 10);
      else if (c >= 'A' && c <= 'F') value |= static_cast<uint32_t>(c - 'A' + 10);
      else fail("invalid \\u escape");
    }
    return value;
  }

  std::string parseString() {
    ++pos_;  // opening quote
    std::string out;
    while (pos_ < text_.size()) {
      const char c = text_[pos_++];
      if (c == '"') return out;
      if (c != '\\') {
        out.push_back(c);
        continue;
      }
      if (pos_ >= text_.size()) fail("truncated escape");
      const char e = text_[pos_++];
      switch (e) {
        case '"': out.push_back('"'); break;
        case '\\': out.push_back('\\'); break;
        case '/': out.push_back('/'); break;
        case 'b': out.push_back('\b'); break;
        case 'f': out.push_back('\f'); break;
        case 'n': out.push_back('\n'); break;
        case 'r': out.push_back('\r'); break;
        case 't': out.push_back('\t'); break;
        case 'u': {
          uint32_t cp = parseHex4();
          if (cp >= 0xD800 && cp <= 0xDBFF && pos_ + 1 < text_.size() && text_[pos_] == '\\' &&
              text_[pos_ + 1] == 'u') {
            pos_ += 2;
            const uint32_t low = parseHex4();
            if (low >= 0xDC00 && low <= 0xDFFF) cp = 0x10000 + ((cp - 0xD800) << 10) + (low - 0xDC00);
          }
          appendUtf8(out, cp);
          break;
        }
        default: fail("invalid escape");
      }
    }
    fail("unterminated string");
  }

  Value parseNumber() {
    const size_t start = pos_;
    if (peek() == '-') ++pos_;
    while (pos_ < text_.size() &&
           (std::isdigit(static_cast<unsigned char>(text_[pos_])) || text_[pos_] == '.' ||
            text_[pos_] == 'e' || text_[pos_] == 'E' || text_[pos_] == '+' || text_[pos_] == '-')) {
      ++pos_;
    }
    Value v;
    v.type = Value::Type::Number;
    try {
      v.number = std::stod(text_.substr(start, pos_ - start));
    } catch (const std::exception&) {
      fail("invalid number");
    }
    return v;
  }
};
}  // namespace

const Value& Value::at(const std::string& key) const {
  if (type != Type::Object) return kNullValue;
  auto it = object.find(key);
  return it == object.end() ? kNullValue : it->second;
}

bool Value::has(const std::string& key) const {
  return type == Type::Object && object.find(key) != object.end();
}

std::string Value::asString(const std::string& fallback) const {
  return type == Type::String ? string : fallback;
}

double Value::asNumber(double fallback) const {
  return type == Type::Number ? number : fallback;
}

int Value::asInt(int fallback) const {
  return type == Type::Number ? static_cast<int>(number) : fallback;
}

bool Value::asBool(bool fallback) const {
  return type == Type::Bool ? boolean : fallback;
}

Value parse(const std::string& text) { return Parser(text).parseDocument(); }

Value parseFile(const std::string& path) {
  std::ifstream input(path, std::ios::binary);
  if (!input) throw std::runtime_error("cannot open JSON file: " + path);
  std::ostringstream buffer;
  buffer << input.rdbuf();
  return parse(buffer.str());
}

}  // namespace json
}  // namespace fi
