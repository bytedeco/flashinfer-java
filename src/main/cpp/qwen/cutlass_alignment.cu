#include "qwen_cutlass_alignment.h"

#include <ATen/ATen.h>
#include <ATen/ops/from_blob.h>
#include <ATen/ops/matmul.h>
#include <ATen/ops/randn.h>
#include <ATen/ops/empty.h>
#include <c10/core/ScalarType.h>
#include <cuda_runtime.h>
#include <cutlass/cutlass.h>
#include <cutlass/gemm/device/gemm.h>

#include <algorithm>
#include <cmath>
#include <fstream>
#include <stdexcept>
#include <string>
#include <vector>

#include "json.h"

namespace fi {
namespace qwen {
namespace {

using ColumnMajor = cutlass::layout::ColumnMajor;
using Gemm = cutlass::gemm::device::Gemm<float, ColumnMajor, float, ColumnMajor, float, ColumnMajor>;

}  // namespace

double lmHeadLmHeadMaxError(const std::string &modelDir) {
  std::ifstream file(modelDir + "/model.safetensors", std::ios::binary);
  if (!file) throw std::runtime_error("cannot open model.safetensors");
  uint64_t headerLength = 0;
  for (int i = 0; i < 8; ++i) {
    unsigned char byte = 0;
    file.read(reinterpret_cast<char *>(&byte), 1);
    headerLength |= static_cast<uint64_t>(byte) << (8 * i);
  }
  std::string headerText(headerLength, '\0');
  file.read(headerText.data(), headerLength);
  auto root = json::parse(headerText);
  const auto &spec = root.at("lm_head.weight");
  if (spec.at("dtype").asString() != "BF16") throw std::runtime_error("unexpected lm_head dtype");
  const auto &offsets = spec.at("data_offsets");
  size_t begin = static_cast<size_t>(offsets.array.at(0).asNumber());
  size_t end = static_cast<size_t>(offsets.array.at(1).asNumber());
  const auto &shape = spec.at("shape");
  int64_t rows = static_cast<int64_t>(shape.array.at(0).asNumber());
  int64_t cols = static_cast<int64_t>(shape.array.at(1).asNumber());

  std::ifstream all(modelDir + "/model.safetensors", std::ios::binary);
  all.seekg(static_cast<std::streamoff>(8 + headerLength + begin));
  std::vector<uint16_t> weights(end - begin);
  all.read(reinterpret_cast<char *>(weights.data()), weights.size());

  // Compute expected as W*x using the same FP32 values CUTLASS will consume,
  // removing BF16 rounding from the comparison.
  at::Tensor torchW = at::from_blob(
      const_cast<uint16_t *>(weights.data()), {rows, cols},
      at::TensorOptions().dtype(at::kBFloat16)).to(c10::kFloat);
  at::Tensor x = at::randn({cols}, at::TensorOptions().dtype(c10::kFloat));
  at::Tensor expected = at::matmul(torchW, x).contiguous();
  const float *xp = x.data_ptr<float>();

  std::vector<float> a(cols), bt(rows * cols), c(rows);
  for (int64_t i = 0; i < cols; ++i) a[i] = xp[i];
  const float *w = torchW.data_ptr<float>();
  // Build W^T explicitly in column-major-friendly order: bt[k + i*cols] = W[i,k].
  for (int64_t i = 0; i < rows; ++i)
    for (int64_t k = 0; k < cols; ++k) bt[k + i * cols] = w[i * cols + k];

  float *dA = nullptr, *dB = nullptr, *dC = nullptr;
  cudaMalloc(&dA, a.size() * sizeof(float));
  cudaMalloc(&dB, bt.size() * sizeof(float));
  cudaMalloc(&dC, c.size() * sizeof(float));
  cudaMemcpy(dA, a.data(), a.size() * sizeof(float), cudaMemcpyHostToDevice);
  cudaMemcpy(dB, bt.data(), bt.size() * sizeof(float), cudaMemcpyHostToDevice);

  Gemm gemm;
    // x is the column-major [1,k] matrix: x[row + col*lda] = a[col], lda = 1.
  // W^T is column-major [k,rows] with ldb = cols: W^T[k,i] = w[i*cols+k].
  // C is column-major [1,rows], ldc = 1.
  typename Gemm::Arguments args({1, static_cast<int>(rows), static_cast<int>(cols)},
                                {dA, 1}, {dB, static_cast<int>(cols)},
                                {dC, 1}, {dC, 1},
                                {1.0f, 0.0f});
  if (gemm(args) != cutlass::Status::kSuccess) throw std::runtime_error("CUTLASS lm_head GEMM failed");
  cudaMemcpy(c.data(), dC, c.size() * sizeof(float), cudaMemcpyDeviceToHost);
  cudaDeviceSynchronize();

  const float *ep = expected.data_ptr<float>();
  double maxError = 0.0;
  for (int64_t i = 0; i < rows; ++i)
    maxError = std::max(maxError, std::abs(static_cast<double>(c[i] - ep[i])));

  cudaFree(dA);
  cudaFree(dB);
  cudaFree(dC);
  return maxError;
}

}  // namespace qwen
}  // namespace fi
