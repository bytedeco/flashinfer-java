// Smoke test for the HuggingFace tokenizers C++ wrapper.
//
//   g++ -std=c++17 -O2 -I flashinfer-java/src/main/cpp/qwen \
//       -I integrations/tokenizers/upstream/tokenizers/include \
//       flashinfer-java/tools/hf_tokenizer_smoke.cpp \
//       flashinfer-java/src/main/cpp/qwen/hf_tokenizer.cpp \
//       -L nativebridge/integrations/tokenizers/java-bindings/build \
//       -ltokenizers_jni -Wl,-rpath,$PWD/nativebridge/integrations/tokenizers/java-bindings/build \
//       -o /tmp/hf_tokenizer_smoke
#include <cstdint>
#include <cstdio>
#include <string>
#include <vector>

#include "hf_tokenizer.h"

int main(int argc, char** argv) {
  const std::string path = argc > 1 ? argv[1] : "/home/muller/models/Qwen3-0.6B/tokenizer.json";
  const std::string text = argc > 2 ? argv[2] : "你好，世界！Qwen3 分词器测试。";
  try {
    fi::qwen::HfTokenizer tokenizer = fi::qwen::HfTokenizer::fromFile(path);
    std::printf("vocab size: %lld\n", static_cast<long long>(tokenizer.vocabularySize()));

    const std::vector<int32_t> ids = tokenizer.encode(text, true);
    std::printf("text:   %s\nids:    ", text.c_str());
    for (int32_t id : ids) std::printf("%d ", id);
    std::printf("\ncount:  %zu\n", ids.size());

    const std::string roundTrip = tokenizer.decode(ids, true);
    std::printf("decode: %s\nmatch:  %s\n", roundTrip.c_str(), roundTrip == text ? "yes" : "no");
    return roundTrip == text ? 0 : 1;
  } catch (const std::exception& e) {
    std::fprintf(stderr, "error: %s\n", e.what());
    return 2;
  }
}
