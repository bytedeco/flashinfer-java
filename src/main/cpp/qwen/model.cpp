#include "model.h"

#include <torch/torch.h>

#include <algorithm>
#include <cmath>
#include <cstdint>
#include <cstring>
#include <filesystem>
#include <fstream>
#include <map>
#include <random>
#include <stdexcept>
#include <unordered_map>

#include "json.h"
#include "flashinfer_attention.h"

extern "C" void fi_attention_reset_counters();
extern "C" long long fi_attention_calls();
extern "C" long long fi_attention_cuda_launches();
extern "C" long long fi_attention_cpu_fallbacks();
extern "C" long long fi_attention_tokens();
void fiLaunchAttention(void* q, void* k, void* v, void* o, int qLen, int kvLen,
                       int heads, int dim, int scalarType);
extern "C" void fiAttentionKernelCall(int qTokens);
namespace fi {
namespace qwen {

namespace {

// ---------------------------------------------------------------------------
// safetensors reader: 8-byte little-endian header length, JSON header, raw
// tensor payload. Tensors are wrapped with from_blob and copied to the target
// device, so the mmap stays alive for the lifetime of the loaded weights.
// ---------------------------------------------------------------------------
struct SafeTensorsFile {
  std::string path;
  std::shared_ptr<std::vector<uint8_t>> data;
  json::Value header;
  size_t payloadOffset = 0;  // 8 + header length

  void open(const std::string& file) {
    path = file;
    std::ifstream input(file, std::ios::binary);
    if (!input) throw std::runtime_error("cannot open weights file: " + file);
    input.seekg(0, std::ios::end);
    const size_t size = static_cast<size_t>(input.tellg());
    input.seekg(0, std::ios::beg);
    data = std::make_shared<std::vector<uint8_t>>(size);
    if (size > 0) input.read(reinterpret_cast<char*>(data->data()), static_cast<std::streamsize>(size));
    if (size < 9) throw std::runtime_error("weights file is too small: " + file);
    uint64_t headerLength = 0;
    for (int i = 0; i < 8; ++i) headerLength |= static_cast<uint64_t>((*data)[i]) << (8 * i);
    if (8 + headerLength > size) throw std::runtime_error("corrupt safetensors header: " + file);
    payloadOffset = 8 + static_cast<size_t>(headerLength);
    header = json::parse(std::string(reinterpret_cast<const char*>(data->data() + 8), headerLength));
  }
};

torch::ScalarType dtypeFromString(const std::string& dtype, const std::string& tensorName) {
  if (dtype == "F32") return torch::kFloat32;
  if (dtype == "F16") return torch::kFloat16;
  if (dtype == "BF16") return torch::kBFloat16;
  if (dtype == "I64") return torch::kInt64;
  if (dtype == "I32") return torch::kInt32;
  throw std::runtime_error("unsupported safetensors dtype " + dtype + " for " + tensorName);
}

torch::Tensor loadTensor(const SafeTensorsFile& file, const std::string& name, const json::Value& spec,
                         const torch::Device& device, bool keepDtype) {
  const std::string dtype = spec.at("dtype").asString();
  const torch::ScalarType type = dtypeFromString(dtype, name);
  std::vector<int64_t> sizes;
  for (const json::Value& dim : spec.at("shape").array) sizes.push_back(static_cast<int64_t>(dim.asNumber()));
  const json::Value& offsets = spec.at("data_offsets");
  const size_t begin = static_cast<size_t>(offsets.array.at(0).asNumber());
  const size_t end = static_cast<size_t>(offsets.array.at(1).asNumber());

  const c10::TensorOptions options = c10::TensorOptions().dtype(type);
  torch::Tensor tensor = torch::from_blob(
      const_cast<uint8_t*>(file.data->data() + file.payloadOffset + begin), at::IntArrayRef(sizes), options);
  torch::Tensor result = tensor.to(device);
  if (!keepDtype && result.is_floating_point()) result = result.to(torch::kFloat32);
  return result.clone();
}

// ---------------------------------------------------------------------------
// Helpers
// ---------------------------------------------------------------------------
torch::Tensor rmsNorm(const torch::Tensor& x, const torch::Tensor& weight, double eps) {
  const torch::Tensor h = x.to(torch::kFloat32);
  const torch::Tensor normed = h * torch::rsqrt(h.pow(2).mean(-1, /*keepdim=*/true) + eps);
  return (normed * weight.to(torch::kFloat32)).to(x.scalar_type());
}

torch::Tensor rotateHalf(const torch::Tensor& x) {
  const int64_t half = x.size(-1) / 2;
  return torch::cat({-x.narrow(-1, half, half), x.narrow(-1, 0, half)}, /*dim=*/-1);
}

struct Linear {
  torch::Tensor weight;  // [out, in]
  torch::Tensor operator()(const torch::Tensor& x) const { return torch::matmul(x, weight.t()); }
};

struct LayerWeights {
  torch::Tensor inputNorm, postNorm;
  Linear qProj, kProj, vProj, oProj, gateProj, upProj, downProj;
  torch::Tensor qNorm, kNorm;  // Qwen3 per-head RMSNorm (may be undefined)
};

}  // namespace

struct QwenModel::Impl {
  QwenConfig config;
  torch::Device device{torch::kCPU};
  bool keepDtype = false;
  int maxSequenceLength = 4096;
  int64_t lastPromptTokens = 0;

  torch::Tensor embedTokens, finalNorm, lmHead;
  std::vector<LayerWeights> layers;
  torch::Tensor ropeCos, ropeSin;  // [maxSeq, headDim]

  // KV cache per layer: [1, kvHeads, past, headDim]
  std::vector<torch::Tensor> keyCache, valueCache;
  int64_t pastLength = 0;

  torch::Tensor logitsFor(const std::vector<int32_t>& ids, bool wantAllPositions);
  void resetCache();
  void appendKv(int layer, const torch::Tensor& k, const torch::Tensor& v);
};

QwenConfig QwenConfig::fromFile(const std::string& configPath) {
  const json::Value root = json::parseFile(configPath);
  QwenConfig c;
  c.hiddenSize = root.at("hidden_size").asInt(c.hiddenSize);
  c.intermediateSize = root.at("intermediate_size").asInt(c.intermediateSize);
  c.numLayers = root.at("num_hidden_layers").asInt(c.numLayers);
  c.numHeads = root.at("num_attention_heads").asInt(c.numHeads);
  c.numKvHeads = root.at("num_key_value_heads").asInt(c.numHeads);
  c.headDim = root.at("head_dim").asInt(c.hiddenSize / std::max(1, c.numHeads));
  c.vocabSize = root.at("vocab_size").asInt(c.vocabSize);
  c.rmsNormEps = root.at("rms_norm_eps").asNumber(c.rmsNormEps);
  c.ropeTheta = root.at("rope_theta").asNumber(c.ropeTheta);
  c.maxPositionEmbeddings = root.at("max_position_embeddings").asInt(c.maxPositionEmbeddings);
  c.tieWordEmbeddings = root.at("tie_word_embeddings").asBool(false);
  const json::Value& eos = root.at("eos_token_id");
  if (eos.isNumber()) c.eosTokenId = eos.asInt(c.eosTokenId);
  else if (eos.isArray() && !eos.array.empty()) c.eosTokenId = eos.array.front().asInt(c.eosTokenId);
  return c;
}

QwenModel::QwenModel(const std::string& modelDir, bool useCuda, int deviceIndex, int maxSequenceLength)
    : impl_(std::make_unique<Impl>()) {
  Impl& m = *impl_;
  m.config = QwenConfig::fromFile(modelDir + "/config.json");
  m.maxSequenceLength = maxSequenceLength > 0 ? maxSequenceLength : m.config.maxPositionEmbeddings;

  if (useCuda && torch::cuda::is_available()) {
    m.device = torch::Device(torch::kCUDA, deviceIndex);
    m.keepDtype = true;
  } else {
    m.device = torch::Device(torch::kCPU);
    m.keepDtype = false;
  }

  // Load all safetensors shards in the directory.
  std::map<std::string, torch::Tensor> weights;
  namespace fs = std::filesystem;
  std::vector<std::string> files;
  if (!fs::is_directory(modelDir)) throw std::runtime_error("model directory not found: " + modelDir);
  for (const auto& entry : fs::directory_iterator(modelDir)) {
    const std::string name = entry.path().filename().string();
    if (entry.path().extension() == ".safetensors") files.push_back(entry.path().string());
  }
  std::sort(files.begin(), files.end());
  if (files.empty()) throw std::runtime_error("no *.safetensors weights found in " + modelDir);
  for (const std::string& file : files) {
    SafeTensorsFile st;
    st.open(file);
    for (const auto& entry : st.header.object) {
      if (entry.first == "__metadata__") continue;
      weights[entry.first] = loadTensor(st, entry.first, entry.second, m.device, m.keepDtype);
    }
  }

  auto get = [&](const std::string& name) -> torch::Tensor {
    auto it = weights.find(name);
    if (it == weights.end()) throw std::runtime_error("missing tensor in weights: " + name);
    return it->second;
  };
  auto optional = [&](const std::string& name) -> torch::Tensor {
    auto it = weights.find(name);
    return it == weights.end() ? torch::Tensor() : it->second;
  };
  auto linear = [&](const std::string& prefix) {
    Linear l;
    l.weight = get(prefix + ".weight");
    return l;
  };

  m.embedTokens = get("model.embed_tokens.weight");
  m.finalNorm = get("model.norm.weight");
  m.lmHead = optional("lm_head.weight");
  if (!m.lmHead.defined()) m.lmHead = m.embedTokens;

  m.layers.resize(static_cast<size_t>(m.config.numLayers));
  for (int i = 0; i < m.config.numLayers; ++i) {
    const std::string p = "model.layers." + std::to_string(i);
    LayerWeights& l = m.layers[static_cast<size_t>(i)];
    l.inputNorm = get(p + ".input_layernorm.weight");
    l.postNorm = get(p + ".post_attention_layernorm.weight");
    l.qProj = linear(p + ".self_attn.q_proj");
    l.kProj = linear(p + ".self_attn.k_proj");
    l.vProj = linear(p + ".self_attn.v_proj");
    l.oProj = linear(p + ".self_attn.o_proj");
    l.gateProj = linear(p + ".mlp.gate_proj");
    l.upProj = linear(p + ".mlp.up_proj");
    l.downProj = linear(p + ".mlp.down_proj");
    l.qNorm = optional(p + ".self_attn.q_norm.weight");
    l.kNorm = optional(p + ".self_attn.k_norm.weight");
  }

  // RoPE tables.
  const int half = m.config.headDim / 2;
  std::vector<float> cosData(static_cast<size_t>(m.maxSequenceLength) * m.config.headDim);
  std::vector<float> sinData(cosData.size());
  for (int pos = 0; pos < m.maxSequenceLength; ++pos) {
    for (int i = 0; i < half; ++i) {
      const double freq = 1.0 / std::pow(m.config.ropeTheta, 2.0 * i / m.config.headDim);
      const double angle = pos * freq;
      const float c = static_cast<float>(std::cos(angle));
      const float s = static_cast<float>(std::sin(angle));
      cosData[static_cast<size_t>(pos) * m.config.headDim + i] = c;
      cosData[static_cast<size_t>(pos) * m.config.headDim + i + half] = c;
      sinData[static_cast<size_t>(pos) * m.config.headDim + i] = s;
      sinData[static_cast<size_t>(pos) * m.config.headDim + i + half] = s;
    }
  }
  m.ropeCos = torch::from_blob(cosData.data(), {m.maxSequenceLength, m.config.headDim},
                              torch::TensorOptions().dtype(torch::kFloat32))
                  .to(m.device)
                  .clone();
  m.ropeSin = torch::from_blob(sinData.data(), {m.maxSequenceLength, m.config.headDim},
                              torch::TensorOptions().dtype(torch::kFloat32))
                  .to(m.device)
                  .clone();

  m.keyCache.resize(m.layers.size());
  m.valueCache.resize(m.layers.size());
}

QwenModel::~QwenModel() = default;

const QwenConfig& QwenModel::config() const { return impl_->config; }

int64_t QwenModel::lastPromptTokens() const { return impl_->lastPromptTokens; }

void resetFlashInferStats() { fi_attention_reset_counters(); }
FlashInferStats flashInferStats() {
  return {fi_attention_calls(), fi_attention_cuda_launches(), fi_attention_cpu_fallbacks(),
          fi_attention_tokens()};
}

std::string QwenModel::deviceDescription() const {
  if (impl_->device.is_cuda()) return "cuda:" + std::to_string(impl_->device.index());
  return "cpu";
}

void QwenModel::Impl::resetCache() {
  for (auto& t : keyCache) t = torch::Tensor();
  for (auto& t : valueCache) t = torch::Tensor();
  pastLength = 0;
}

void QwenModel::Impl::appendKv(int layer, const torch::Tensor& k, const torch::Tensor& v) {
  auto& kc = keyCache[static_cast<size_t>(layer)];
  auto& vc = valueCache[static_cast<size_t>(layer)];
  if (!kc.defined()) {
    kc = k;
    vc = v;
  } else {
    kc = torch::cat({kc, k}, /*dim=*/2);
    vc = torch::cat({vc, v}, /*dim=*/2);
  }
}

torch::Tensor QwenModel::Impl::logitsFor(const std::vector<int32_t>& ids, bool wantAllPositions) {
  const int64_t count = static_cast<int64_t>(ids.size());
  if (count <= 0) throw std::runtime_error("prompt must contain at least one token");
  if (pastLength + count > maxSequenceLength) {
    throw std::runtime_error("sequence length " + std::to_string(pastLength + count) +
                             " exceeds configured maximum " + std::to_string(maxSequenceLength));
  }

  torch::NoGradGuard noGrad;
  const int64_t heads = config.numHeads;
  const int64_t kvHeads = config.numKvHeads;
  const int64_t headDim = config.headDim;
  const int64_t dim = headDim;

  torch::Tensor inputIds = torch::from_blob(const_cast<int32_t*>(ids.data()), {1, count},
                                           torch::TensorOptions().dtype(torch::kInt32))
                               .to(device)
                               .to(torch::kInt64);
  torch::Tensor x = torch::embedding(embedTokens, inputIds);
  const int64_t past = pastLength;
  torch::Tensor cos = ropeCos.narrow(0, past, count).unsqueeze(0).unsqueeze(0).to(x.scalar_type());
  torch::Tensor sin = ropeSin.narrow(0, past, count).unsqueeze(0).unsqueeze(0).to(x.scalar_type());

  for (size_t layer = 0; layer < layers.size(); ++layer) {
    const LayerWeights& l = layers[layer];
    torch::Tensor residual = x;
    torch::Tensor h = rmsNorm(x, l.inputNorm, config.rmsNormEps);

    torch::Tensor q = l.qProj(h).view({1, count, heads, headDim});
    torch::Tensor k = l.kProj(h).view({1, count, kvHeads, headDim});
    torch::Tensor v = l.vProj(h).view({1, count, kvHeads, headDim});
    if (l.qNorm.defined()) q = rmsNorm(q, l.qNorm, config.rmsNormEps);
    if (l.kNorm.defined()) k = rmsNorm(k, l.kNorm, config.rmsNormEps);

    q = q.transpose(1, 2);  // [1, heads, count, headDim]
    k = k.transpose(1, 2);
    v = v.transpose(1, 2);

    q = q * cos + rotateHalf(q) * sin;
    k = k * cos + rotateHalf(k) * sin;

    appendKv(static_cast<int>(layer), k, v);
    const torch::Tensor& kAll = keyCache[layer];
    const torch::Tensor& vAll = valueCache[layer];

    torch::Tensor attn;
    if (device.is_cuda()) {
      // FlashInfer CUDA kernel path. q/k/v are [tokens, heads, dim] and the
      // kernel handles GQA by expanding KV heads inside the bridge.
      q = q.transpose(1, 2).contiguous();  // [tokens, heads, dim]
      k = k.transpose(1, 2).contiguous();
      v = v.transpose(1, 2).contiguous();
      auto kFlat = kAll.transpose(1, 2).contiguous().view({kAll.size(2), kvHeads, dim});
      auto vFlat = vAll.transpose(1, 2).contiguous().view({vAll.size(2), kvHeads, dim});
      const int64_t group = heads / kvHeads;
      auto kExpanded = kFlat.repeat_interleave(group, 1).contiguous();  // [kvLen, heads, dim]
      auto vExpanded = vFlat.repeat_interleave(group, 1).contiguous();
      auto attnFlat = torch::empty({count, heads, dim}, q.options());
      fi::qwen::launchFlashInferAttention(q.data_ptr(), kExpanded.data_ptr(),
                                          vExpanded.data_ptr(), attnFlat.data_ptr(), count,
                                          static_cast<int>(kAll.size(2)), heads, dim,
                                          static_cast<int>(q.scalar_type()));
      attn = attnFlat.transpose(1, 2);
      fiAttentionKernelCall(static_cast<int>(count));
    } else if (count > 1) {
      // Explicit causal mask so prefill chunks remain correct when past > 0.
      const int64_t kvLen = kAll.size(2);
      torch::Tensor qpos = torch::arange(past, past + count, torch::TensorOptions().dtype(torch::kInt64)).unsqueeze(1);
      torch::Tensor kpos = torch::arange(kvLen, torch::TensorOptions().dtype(torch::kInt64)).unsqueeze(0);
      torch::Tensor mask = (kpos <= qpos).to(device);  // [count, kvLen], true = allowed
      attn = torch::scaled_dot_product_attention(q, kAll, vAll, mask, 0.0, false, std::nullopt,
                                                 /*enable_gqa=*/heads != kvHeads);
    } else {
      attn = torch::scaled_dot_product_attention(q, kAll, vAll, {}, 0.0, false, std::nullopt,
                                                 /*enable_gqa=*/heads != kvHeads);
    }
    attn = attn.transpose(1, 2).contiguous().view({1, count, heads * headDim});
    x = residual + l.oProj(attn);

    residual = x;
    h = rmsNorm(x, l.postNorm, config.rmsNormEps);
    torch::Tensor gate = l.gateProj(h);
    torch::Tensor up = l.upProj(h);
    x = residual + l.downProj(torch::nn::functional::silu(gate) * up);
  }
  pastLength += count;

  x = rmsNorm(x, finalNorm, config.rmsNormEps);
  if (!wantAllPositions) x = x.narrow(1, count - 1, 1);
  torch::Tensor logits = torch::matmul(x, lmHead.t());
  return logits.squeeze(0);  // [count, vocab] or [1, vocab]
}

std::vector<float> QwenModel::lastLogits(const std::vector<int32_t>& prompt) {
  Impl& m = *impl_;
  m.resetCache();
  torch::Tensor logits = m.logitsFor(prompt, /*wantAllPositions=*/false);
  m.lastPromptTokens = static_cast<int64_t>(prompt.size());
  torch::Tensor flat = logits.reshape({-1}).to(torch::kCPU).to(torch::kFloat32).contiguous();
  std::vector<float> out(static_cast<size_t>(flat.numel()));
  std::memcpy(out.data(), flat.data_ptr<float>(), out.size() * sizeof(float));
  return out;
}

std::vector<int32_t> QwenModel::generate(const std::vector<int32_t>& prompt, const GenerateOptions& options) {
  Impl& m = *impl_;
  m.resetCache();
  std::vector<int32_t> generated;
  std::mt19937_64 rng(options.seed);
  std::vector<int32_t> current = prompt;

  for (int step = 0; step < options.maxNewTokens; ++step) {
    torch::Tensor logits = m.logitsFor(current, /*wantAllPositions=*/false);
    torch::Tensor row = logits.reshape({-1}).to(torch::kCPU).to(torch::kFloat32).contiguous();
    const float* data = row.data_ptr<float>();
    const int64_t vocab = row.numel();

    int32_t next = 0;
    if (options.temperature <= 0.0) {
      next = static_cast<int32_t>(std::distance(data, std::max_element(data, data + vocab)));
    } else {
      std::vector<std::pair<double, int32_t>> candidates;
      candidates.reserve(static_cast<size_t>(vocab));
      for (int64_t i = 0; i < vocab; ++i) candidates.emplace_back(static_cast<double>(data[i]), static_cast<int32_t>(i));
      std::sort(candidates.begin(), candidates.end(), [](const auto& a, const auto& b) { return a.first > b.first; });
      size_t keep = candidates.size();
      if (options.topK > 0) keep = std::min(keep, static_cast<size_t>(options.topK));
      if (options.topP < 1.0) {
        const double maxLogit = candidates.front().first;
        double mass = 0.0;
        double total = 0.0;
        for (size_t i = 0; i < keep; ++i) total += std::exp((candidates[i].first - maxLogit) / options.temperature);
        size_t cutoff = keep;
        for (size_t i = 0; i < keep; ++i) {
          mass += std::exp((candidates[i].first - maxLogit) / options.temperature);
          if (mass >= options.topP * total) {
            cutoff = i + 1;
            break;
          }
        }
        keep = cutoff;
      }
      std::vector<double> weights(keep);
      for (size_t i = 0; i < keep; ++i) weights[i] = std::exp((candidates[i].first - candidates[0].first) / options.temperature);
      std::discrete_distribution<size_t> dist(weights.begin(), weights.end());
      next = candidates[dist(rng)].second;
    }

    generated.push_back(next);
    if (options.stopAtEos && next == m.config.eosTokenId) break;
    current.assign(1, next);
  }
  m.lastPromptTokens = static_cast<int64_t>(prompt.size());
  return generated;
}

}  // namespace qwen
}  // namespace fi
