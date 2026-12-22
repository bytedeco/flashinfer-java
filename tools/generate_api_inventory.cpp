// C++ generator for a Java inventory of FlashInfer's public API.
// It scans every public C++ header and emits Java declarations with source
// locations. No Python is used by the generator or by the runtime bridge.
#include <algorithm>
#include <filesystem>
#include <fstream>
#include <iostream>
#include <map>
#include <regex>
#include <set>
#include <sstream>
#include <string>
#include <vector>

namespace fs = std::filesystem;

struct FunctionOccurrence {
  std::string ns;
  std::string header;
  int line = 0;
};

struct Declaration {
  std::string kind;
  std::string header;
  int line = 0;
  std::vector<std::string> values;
  std::vector<std::string> fields;
  std::vector<FunctionOccurrence> functions;
};

static std::string replaceAll(std::string value, const std::string& from, const std::string& to) {
  size_t pos = 0;
  while ((pos = value.find(from, pos)) != std::string::npos) {
    value.replace(pos, from.size(), to);
    pos += to.size();
  }
  return value;
}

static int countLines(const std::string& text, size_t position) {
  return static_cast<int>(std::count(text.begin(), text.begin() + static_cast<std::ptrdiff_t>(position), '\n')) + 1;
}

static std::string trim(const std::string& value) {
  size_t begin = value.find_first_not_of(" \t\r\n");
  if (begin == std::string::npos) return "";
  size_t end = value.find_last_not_of(" \t\r\n");
  return value.substr(begin, end - begin + 1);
}

std::string javaIdentifier(const std::string& raw) {
  std::string cleaned;
  for (char c : raw) cleaned += (std::isalnum(static_cast<unsigned char>(c)) || c == '_') ? c : '_';
  if (!cleaned.empty() && std::isdigit(static_cast<unsigned char>(cleaned[0]))) cleaned = "T" + cleaned;
  static const std::set<std::string> reserved = {
      "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class",
      "const", "continue", "default", "do", "double", "else", "enum", "extends", "false",
      "final", "finally", "float", "for", "goto", "if", "implements", "import", "instanceof",
      "int", "interface", "long", "native", "new", "null", "package", "private", "protected",
      "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized",
      "this", "throw", "throws", "transient", "true", "try", "void", "volatile", "while",
      "record", "sealed", "permits", "yield", "var"};
  if (reserved.count(cleaned)) {
    cleaned = "Cpp" + std::string(1, static_cast<char>(std::toupper(static_cast<unsigned char>(cleaned[0]))))
              + cleaned.substr(1);
  }
  return cleaned;
}

static std::string upper(std::string value) {
  for (char& c : value) c = static_cast<char>(std::toupper(static_cast<unsigned char>(c)));
  return value;
}

static bool writeFile(const fs::path& path, const std::string& content) {
  std::ofstream out(path, std::ios::binary);
  if (!out) return false;
  out << content;
  return true;
}

int main(int argc, char** argv) {
  fs::path source = argc > 1 ? argv[1] : "../flashinfer/include/flashinfer";
  fs::path output = argc > 2 ? argv[2] : "src/main/java/ai/flashinfer/generated";
  fs::path manifest = argc > 3 ? argv[3] : "build/api-inventory.json";
  if (!fs::exists(source)) {
    std::cerr << "source directory not found: " << source << "\n";
    return 1;
  }
  fs::create_directories(output);
  fs::create_directories(manifest.parent_path());

  std::map<std::string, Declaration> model;
  const std::regex declRegex(
      R"(^\s*(?:template\s*<[^>]*>\s*)?(class|struct|enum(?:\s+class)?)\s+([A-Za-z_]\w*))",
      std::regex::multiline);
  const std::regex funcRegex(
      R"(^\s*(?:template\s*<[^>]*>\s*)?(?:(?:__host__|__device__|inline|static|constexpr|extern)\s+)*(?:[A-Za-z_]\w*(?:\s*<[^>{};]*?>)?\s*[*&]?\s+)+([A-Za-z_]\w*)\s*\()",
      std::regex::multiline);
  const std::regex valueRegex(R"(^\s*([A-Z][A-Z0-9_]*)\s*(?:=\s*[^,;]+)?[,;])", std::regex::multiline);
  const std::regex fieldRegex(
      R"(^\s*(?:const\s+)?[A-Za-z_]\w*(?:\s*<[^>{};]*?>)?\s+([a-z_]\w*)\s*;)",
      std::regex::multiline);
  const std::set<std::string> ignoredFunctions = {
      "if", "for", "while", "switch", "sizeof", "decltype", "return", "namespace",
      "using", "typedef", "static_assert", "template"};

  for (const auto& entry : fs::recursive_directory_iterator(source)) {
    if (!entry.is_regular_file()) continue;
    std::string ext = entry.path().extension().string();
    if (ext != ".h" && ext != ".hpp" && ext != ".cuh") continue;
    std::ifstream input(entry.path(), std::ios::binary);
    std::string text((std::istreambuf_iterator<char>(input)), std::istreambuf_iterator<char>());
    std::string header = entry.path().lexically_relative(source).generic_string();

    for (std::sregex_iterator it(text.begin(), text.end(), declRegex), end; it != end; ++it) {
      std::string kind = (*it)[1].str();
      std::string name = (*it)[2].str();
      Declaration& decl = model[name];
      if (decl.header.empty()) {
        decl.kind = kind.rfind("enum", 0) == 0 ? "enum" : "class";
        decl.header = header;
        decl.line = countLines(text, static_cast<size_t>(it->position()));
      }
      size_t blockStart = static_cast<size_t>(it->position()) + it->length();
      size_t stop = kind.rfind("enum", 0) == 0 ? text.find('}', blockStart) : text.find("};", blockStart);
      if (stop == std::string::npos) continue;
      std::string block = text.substr(blockStart, stop - blockStart);
      if (kind.rfind("enum", 0) == 0) {
        for (std::sregex_iterator vit(block.begin(), block.end(), valueRegex), vend; vit != vend; ++vit)
          decl.values.push_back((*vit)[1].str());
      } else {
        for (std::sregex_iterator fit(block.begin(), block.end(), fieldRegex), fend;
             fit != fend && decl.fields.size() < 40; ++fit)
          decl.fields.push_back((*fit)[1].str());
      }
    }

    for (std::sregex_iterator it(text.begin(), text.end(), funcRegex), end; it != end; ++it) {
      std::string name = (*it)[1].str();
      if (ignoredFunctions.count(name)) continue;
      Declaration& decl = model[name];
      if (decl.header.empty()) {
        decl.kind = "function";
        decl.header = header;
        decl.line = countLines(text, static_cast<size_t>(it->position()));
      }
      std::string ns = header;
      size_t dot = ns.find_last_of('.');
      if (dot != std::string::npos) ns.resize(dot);
      for (char& c : ns) c = c == '/' ? '_' : c;
      decl.functions.push_back({ns, header, countLines(text, static_cast<size_t>(it->position()))});
    }
  }

  std::ostringstream inventory;
  inventory << "package ai.flashinfer.generated;\n\n"
            << "/** Machine-generated inventory of FlashInfer's public C++ API. */\n"
            << "public final class FlashInferApiInventory {\n";
  std::set<std::string> constants;
  for (const auto& [name, decl] : model) {
    std::string base = upper(javaIdentifier(name));
    std::string constant = base;
    int suffix = 2;
    while (constants.count(constant)) constant = base + "_" + std::to_string(suffix++);
    constants.insert(constant);
    inventory << "    /** " << decl.header << ":" << decl.line << " */\n"
              << "    public static final String " << constant << " = \"" << replaceAll(name, "\\", "\\\\") << "\";\n";
  }
  inventory << "}\n";
  writeFile(output / "FlashInferApiInventory.java", inventory.str());

  for (const auto& [name, decl] : model) {
    std::string cls = javaIdentifier(name);
    std::ostringstream java;
    java << "package ai.flashinfer.generated;\n\n"
         << "/** Generated from " << decl.header << ":" << decl.line << " (" << decl.kind << "). */\n";
    if (decl.kind == "enum") {
      java << "public enum " << cls << " {\n";
      std::set<std::string> values(decl.values.begin(), decl.values.end());
      if (values.empty()) values.insert("UNSPECIFIED");
      bool first = true;
      for (const auto& value : values) {
        if (!first) java << ", ";
        java << javaIdentifier(value);
        first = false;
      }
      java << ";\n}\n";
    } else {
      java << "public final class " << cls << " implements ai.flashinfer.NativeMappable {\n"
           << "    private final long address;\n"
           << "    public " << cls << "(long address) { this.address = address; }\n"
           << "    @Override public long address() { return address; }\n";
      std::set<std::string> fields;
      for (const auto& field : decl.fields) {
        std::string base = javaIdentifier(field);
        std::string safe = base;
        int suffix = 2;
        while (fields.count(safe) || safe == "address" || safe == "close")
          safe = base + "_" + std::to_string(suffix++);
        fields.insert(safe);
        java << "    /** Mapped field from " << decl.header << ". */\n"
             << "    public native long " << safe << "();\n";
      }
      std::set<std::string> methods;
      int shown = 0;
      for (const auto& function : decl.functions) {
        if (shown++ >= 80) break;
        std::string base = javaIdentifier(function.ns + "_" + name);
        std::string safe = base;
        int suffix = 2;
        while (methods.count(safe)) safe = base + "_" + std::to_string(suffix++);
        methods.insert(safe);
        java << "    /** " << function.header << ":" << function.line << " */\n"
             << "    public static native void " << safe << "();\n";
      }
      java << "}\n";
    }
    writeFile(output / (cls + ".java"), java.str());
  }

  std::ostringstream json;
  json << "{\n";
  bool firstType = true;
  for (const auto& [name, decl] : model) {
    if (!firstType) json << ",\n";
    firstType = false;
    json << "  \"" << replaceAll(name, "\"", "\\\"") << "\": {\"kind\":\"" << decl.kind
         << "\",\"header\":\"" << replaceAll(decl.header, "\"", "\\\"")
         << "\",\"line\":" << decl.line
         << ",\"functions\":" << decl.functions.size()
         << ",\"values\":" << decl.values.size()
         << ",\"fields\":" << decl.fields.size() << "}";
  }
  json << "\n}\n";
  writeFile(manifest, json.str());

  std::cout << "generated " << model.size() << " public declarations; manifest=" << manifest << "\n";
  return 0;
}
