// Minimal dependency-free JSON reader used to parse HuggingFace config and
// tokenizer files without a Python runtime.
#pragma once

#include <cstdint>
#include <map>
#include <memory>
#include <string>
#include <vector>

namespace fi {
namespace json {

struct Value {
  enum class Type { Null, Bool, Number, String, Array, Object };

  Type type = Type::Null;
  bool boolean = false;
  double number = 0.0;
  std::string string;
  std::vector<Value> array;
  std::map<std::string, Value> object;

  bool isNull() const { return type == Type::Null; }
  bool isObject() const { return type == Type::Object; }
  bool isArray() const { return type == Type::Array; }
  bool isString() const { return type == Type::String; }
  bool isNumber() const { return type == Type::Number; }

  // Object lookup; returns a null Value when absent.
  const Value& at(const std::string& key) const;
  bool has(const std::string& key) const;

  std::string asString(const std::string& fallback = std::string()) const;
  double asNumber(double fallback = 0.0) const;
  int asInt(int fallback = 0) const;
  bool asBool(bool fallback = false) const;
};

// Parses a complete JSON document. Throws std::runtime_error on syntax errors.
Value parse(const std::string& text);
Value parseFile(const std::string& path);

}  // namespace json
}  // namespace fi
