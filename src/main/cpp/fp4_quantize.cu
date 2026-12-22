// Portable NVFP4 / MXFP4 quantization kernels.
//
// Upstream FlashInfer converts float32 to E2M1 with the Blackwell PTX
// instruction `cvt.rn.satfinite.e2m1x2.f32`, which only encodes on sm_100+.
// The *semantics* are fully specified: round-to-nearest-even onto the E2M1 grid
// {0,.5,1,1.5,2,3,4,6} with saturation at 6. That is reproduced here exactly
// with branchless comparisons, so the identical numerics run on every
// architecture this project targets (sm_75..sm_90 included).
//
// NVFP4: 16-element blocks, E4M3 block scale, one fp32 global scale.
// MXFP4: 32-element blocks, UE8M0 (power-of-two) block scale.

#include <cuda_fp16.h>
#include <cuda_bf16.h>
#include <cuda_fp8.h>
#include <cuda_runtime.h>
#include <stdint.h>

namespace {

// Magnitude of an E2M1 code: {0, 0.5, 1, 1.5, 2, 3, 4, 6}.
__device__ __forceinline__ float e2m1DecodeMagnitude(uint32_t code) {
  const float lut[8] = {0.f, 0.5f, 1.f, 1.5f, 2.f, 3.f, 4.f, 6.f};
  return lut[code & 0x7u];
}

// Exact round-to-nearest-even encode of |a| onto the E2M1 grid, saturating at 6.
// The seven decision thresholds are the midpoints between consecutive codes.
// A tie goes to the even code, so even-index thresholds compare with `>` and
// odd-index thresholds with `>=`. Values >= 6 set all seven bits -> code 7.
__device__ __forceinline__ uint32_t e2m1EncodeMagnitude(float a) {
  return static_cast<uint32_t>(a > 0.25f) + static_cast<uint32_t>(a >= 0.75f) +
         static_cast<uint32_t>(a > 1.25f) + static_cast<uint32_t>(a >= 1.75f) +
         static_cast<uint32_t>(a > 2.5f) + static_cast<uint32_t>(a >= 3.5f) +
         static_cast<uint32_t>(a > 5.0f);
}

__device__ __forceinline__ uint32_t e2m1EncodeSigned(float x) {
  const uint32_t bits = __float_as_uint(x);
  const uint32_t sign = (bits >> 28) & 0x8u;  // sign bit into nibble bit 3
  return sign | e2m1EncodeMagnitude(fabsf(x));
}

__device__ __forceinline__ uint8_t toE4M3(float v) {
  __nv_fp8_e4m3 x(v);
  return *reinterpret_cast<uint8_t*>(&x);
}

__device__ __forceinline__ float e4m3ToFloat(uint8_t b) {
  __nv_fp8_e4m3 x;
  *reinterpret_cast<uint8_t*>(&x) = b;
  return static_cast<float>(x);
}

// UE8M0 is exponent-only with round-toward-positive-infinity semantics,
// matching __nv_cvt_float_to_e8m0(value, __NV_SATFINITE, cudaRoundPosInf):
// take the IEEE-754 biased exponent and add one when the mantissa is nonzero.
// 255 encodes NaN, so the result is clamped to 254.
__device__ __forceinline__ uint8_t toUE8M0(float v) {
  const uint32_t bits = __float_as_uint(v);
  const uint32_t biased = (bits >> 23) & 0xFFu;
  const uint32_t mantissa = bits & 0x7FFFFFu;
  uint32_t result = biased + (mantissa != 0u ? 1u : 0u);
  result = min(result, 254u);
  return static_cast<uint8_t>(result);
}

__device__ __forceinline__ float ue8m0ToFloat(uint8_t e) {
  return __int_as_float(static_cast<int>(e) << 23);
}

template <typename InType>
__device__ __forceinline__ float loadAsFloat(const InType* p);

template <>
__device__ __forceinline__ float loadAsFloat<half>(const half* p) {
  return __half2float(*p);
}
template <>
__device__ __forceinline__ float loadAsFloat<__nv_bfloat16>(const __nv_bfloat16* p) {
  return __bfloat162float(*p);
}
template <>
__device__ __forceinline__ float loadAsFloat<float>(const float* p) {
  return *p;
}

// ---------------------------------------------------------------------------
// NVFP4 quantize: one thread per 16-element block.
// Mirrors csrc/fp4_kv_quantization.cu: scale = e4m3(amax / global_scale / 6),
// then each element is encoded from value / (scale * global_scale).
// ---------------------------------------------------------------------------
template <typename InType>
__global__ void nvfp4QuantizeKernel(const InType* __restrict__ input,
                                    const float* __restrict__ globalScale,
                                    uint8_t* __restrict__ out, uint8_t* __restrict__ scaleOut,
                                    int M, int K) {
  constexpr int kBlock = 16;
  const int blocksPerRow = K / kBlock;
  const int idx = blockIdx.x * blockDim.x + threadIdx.x;
  const int row = idx / blocksPerRow;
  const int blk = idx % blocksPerRow;
  if (row >= M) return;

  const int col = blk * kBlock;
  const InType* src = input + static_cast<int64_t>(row) * K + col;

  float amax = 0.f;
  float vals[kBlock];
#pragma unroll
  for (int i = 0; i < kBlock; ++i) {
    vals[i] = loadAsFloat<InType>(src + i);
    amax = fmaxf(amax, fabsf(vals[i]));
  }

  const float gScale = *globalScale;
  // Upstream order: reciprocal(global_scale) * (amax * reciprocal(6)).
  const float sfValue = (1.f / gScale) * (amax * (1.f / 6.f));
  const uint8_t sf = toE4M3(sfValue);
  scaleOut[static_cast<int64_t>(row) * blocksPerRow + blk] = sf;

  const float roundedSf = e4m3ToFloat(sf);
  // Guard the post-rounding scale: a zero scale would turn finite values into NaN.
  const float outputScale = roundedSf != 0.f ? 1.f / (roundedSf * gScale) : 0.f;

  uint32_t packed[2] = {0u, 0u};
#pragma unroll
  for (int i = 0; i < kBlock; ++i) {
    packed[i / 8] |= e2m1EncodeSigned(vals[i] * outputScale) << ((i % 8) * 4);
  }
  uint32_t* dst = reinterpret_cast<uint32_t*>(out + static_cast<int64_t>(row) * (K / 2) + col / 2);
  dst[0] = packed[0];
  dst[1] = packed[1];
}

// ---------------------------------------------------------------------------
// MXFP4 quantize: one thread per 32-element block with a UE8M0 scale.
// ---------------------------------------------------------------------------
template <typename InType>
__global__ void mxfp4QuantizeKernel(const InType* __restrict__ input,
                                    uint8_t* __restrict__ out, uint8_t* __restrict__ scaleOut,
                                    int M, int K) {
  constexpr int kBlock = 32;
  const int blocksPerRow = K / kBlock;
  const int idx = blockIdx.x * blockDim.x + threadIdx.x;
  const int row = idx / blocksPerRow;
  const int blk = idx % blocksPerRow;
  if (row >= M) return;

  const int col = blk * kBlock;
  const InType* src = input + static_cast<int64_t>(row) * K + col;

  float amax = 0.f;
  float vals[kBlock];
#pragma unroll
  for (int i = 0; i < kBlock; ++i) {
    vals[i] = loadAsFloat<InType>(src + i);
    amax = fmaxf(amax, fabsf(vals[i]));
  }

  const uint8_t sf = amax > 0.f ? toUE8M0(amax / 6.f) : 0u;
  scaleOut[static_cast<int64_t>(row) * blocksPerRow + blk] = sf;
  const float dequantScale = sf > 0 ? ue8m0ToFloat(sf) : 0.f;
  const float inv = dequantScale > 0.f ? 1.f / dequantScale : 0.f;

  uint32_t packed[4] = {0u, 0u, 0u, 0u};
#pragma unroll
  for (int i = 0; i < kBlock; ++i) {
    packed[i / 8] |= e2m1EncodeSigned(vals[i] * inv) << ((i % 8) * 4);
  }
  uint32_t* dst = reinterpret_cast<uint32_t*>(out + static_cast<int64_t>(row) * (K / 2) + col / 2);
#pragma unroll
  for (int w = 0; w < 4; ++w) dst[w] = packed[w];
}

// ---------------------------------------------------------------------------
// Dequantize packed FP4 + block scales back to fp32/fp16/bf16.
// ---------------------------------------------------------------------------
template <typename OutType, bool kNvfp4>
__global__ void fp4DequantizeKernel(const uint8_t* __restrict__ in,
                                    const uint8_t* __restrict__ scales,
                                    OutType* __restrict__ out, int M, int K,
                                    float globalScale) {
  constexpr int kBlock = kNvfp4 ? 16 : 32;
  const int col = blockIdx.x * blockDim.x + threadIdx.x;
  const int row = blockIdx.y;
  if (row >= M || col >= K) return;

  const uint8_t sfByte = scales[static_cast<int64_t>(row) * (K / kBlock) + col / kBlock];
  // Upstream nvfp4_kv_dequant applies the global scale multiplicatively:
  // value = E2M1(code) * block_scale * global_scale.
  const float sf = kNvfp4 ? e4m3ToFloat(sfByte) * globalScale : ue8m0ToFloat(sfByte);

  const uint8_t byte = in[static_cast<int64_t>(row) * (K / 2) + col / 2];
  const uint32_t code = (col & 1) ? (byte >> 4) : (byte & 0xFu);
  const float mag = e2m1DecodeMagnitude(code) * sf;
  const float value = (code & 0x8u) ? -mag : mag;

  if constexpr (std::is_same_v<OutType, float>) {
    out[static_cast<int64_t>(row) * K + col] = value;
  } else if constexpr (std::is_same_v<OutType, half>) {
    out[static_cast<int64_t>(row) * K + col] = __float2half(value);
  } else {
    out[static_cast<int64_t>(row) * K + col] = __float2bfloat16(value);
  }
}

// ---------------------------------------------------------------------------
// Swizzled scale-factor indexing (tensorrt_llm::computeSFIndex) on the device.
// ---------------------------------------------------------------------------
__device__ __forceinline__ int64_t swizzledSfIndexDevice(int64_t rowIdx, int64_t colIdx,
                                                        int64_t totalColumn, bool is128x4) {
  constexpr int64_t kColumnGroup0Size = 4;
  const int64_t rowGroup0Size = is128x4 ? 32 : 8;
  const int64_t rowGroup1Size = is128x4 ? rowGroup0Size * 4 : rowGroup0Size;
  const int64_t paddedColumn = (totalColumn + 3) / 4 * 4;
  const int64_t columnIdxInGroup0 = colIdx % kColumnGroup0Size;
  const int64_t columnGroupIdx = colIdx / kColumnGroup0Size;
  const int64_t columnGroupStride = kColumnGroup0Size * rowGroup1Size;
  const int64_t rowIdxInGroup0 = rowIdx % rowGroup0Size;
  const int64_t rowIdxInGroup1 = (rowIdx % rowGroup1Size) / rowGroup0Size;
  const int64_t rowGroupIdx = rowIdx / rowGroup1Size;
  const int64_t rowGroup1Stride = kColumnGroup0Size;
  const int64_t rowGroup0Stride = kColumnGroup0Size * rowGroup1Stride;
  const int64_t rowGroupStride = rowGroup1Size * paddedColumn;
  return columnIdxInGroup0 + columnGroupIdx * columnGroupStride +
         rowIdxInGroup0 * rowGroup0Stride + rowIdxInGroup1 * rowGroup1Stride +
         rowGroupIdx * rowGroupStride;
}

// ---------------------------------------------------------------------------
// MXFP4 dequantize: packed E2M1 nibbles + UE8M0 block scales -> float.
// Numerically identical to tensorrt_llm::mxfp4_dequantize_host, but executed on
// the GPU instead of a host loop.
// ---------------------------------------------------------------------------
__global__ void mxfp4DequantizeKernel(const uint8_t* __restrict__ packed,
                                      const uint8_t* __restrict__ scales,
                                      float* __restrict__ out, int64_t n, int64_t k,
                                      int64_t groupSize) {
  const int64_t packedK = k / 2;
  const int64_t total = n * packedK;
  for (int64_t idx = blockIdx.x * static_cast<int64_t>(blockDim.x) + threadIdx.x; idx < total;
       idx += static_cast<int64_t>(blockDim.x) * gridDim.x) {
    const uint8_t byte = packed[idx];
    const uint32_t low = byte & 0xFu;
    const uint32_t high = (byte & 0xF0u) >> 4;
    const int64_t scaleN = idx / packedK;
    const int64_t scaleK = ((idx * 2) % k) / groupSize;
    const float sf = ue8m0ToFloat(scales[scaleN * (k / groupSize) + scaleK]);
    // LUT with sign: index 8..15 are the negative of 0..7.
    out[2 * idx] = e2m1DecodeMagnitude(low) * ((low & 8u) ? -sf : sf);
    out[2 * idx + 1] = e2m1DecodeMagnitude(high) * ((high & 8u) ? -sf : sf);
  }
}

// MXFP8 dequantize: E4M3 values with UE8M0 scales, swizzled scale-factor layout.
__global__ void mxfp8DequantizeKernel(const uint8_t* __restrict__ value,
                                      const uint8_t* __restrict__ scales,
                                      float* __restrict__ out, int64_t rows, int64_t hiddenDim,
                                      int64_t groups, int layoutCode) {
  constexpr int64_t kSfVecSize = 32;
  const int64_t total = rows * hiddenDim;
  for (int64_t idx = blockIdx.x * static_cast<int64_t>(blockDim.x) + threadIdx.x; idx < total;
       idx += static_cast<int64_t>(blockDim.x) * gridDim.x) {
    const int64_t row = idx / hiddenDim;
    const int64_t col = idx % hiddenDim;
    const int64_t group = col / kSfVecSize;
    int64_t sfIndex;
    if (layoutCode == 0) {
      sfIndex = row * groups + group;
    } else if (layoutCode == 1) {
      sfIndex = swizzledSfIndexDevice(row, group, groups, true);
    } else {
      sfIndex = swizzledSfIndexDevice(row, group, groups, false);
    }
    const float sf = ue8m0ToFloat(scales[sfIndex]);
    __nv_fp8_e4m3 fp8;
    *reinterpret_cast<uint8_t*>(&fp8) = value[idx];
    out[idx] = static_cast<float>(fp8) * sf;
  }
}

}  // namespace

extern "C" void launchFp4Quantize(const void* input, const float* globalScalePtr, uint8_t* out,
                       uint8_t* scales, int M, int K, bool isNvfp4, int dtypeCode,
                       cudaStream_t stream) {
  const int elemsPerThread = isNvfp4 ? 16 : 32;
  const int blocksPerRow = K / elemsPerThread;
  const int total = M * blocksPerRow;
  const int threads = 128;
  const int grid = (total + threads - 1) / threads;

#define FP4_LAUNCH(TYPE)                                                                  \
  do {                                                                                    \
    if (isNvfp4) {                                                                         \
      nvfp4QuantizeKernel<TYPE><<<grid, threads, 0, stream>>>(                              \
          static_cast<const TYPE*>(input), globalScalePtr, out, scales, M, K);              \
    } else {                                                                               \
      mxfp4QuantizeKernel<TYPE><<<grid, threads, 0, stream>>>(                              \
          static_cast<const TYPE*>(input), out, scales, M, K);                              \
    }                                                                                      \
  } while (0)

  switch (dtypeCode) {
    case 0: FP4_LAUNCH(float); break;
    case 1: FP4_LAUNCH(half); break;
    default: FP4_LAUNCH(__nv_bfloat16); break;
  }
#undef FP4_LAUNCH
}

// MXFP4 dequantize on the GPU. packed: [n, k/2] uint8, scales: [n, k/groupSize] uint8,
// out: [n, k] float32.
extern "C" void launchMxfp4Dequantize(const uint8_t* packed, const uint8_t* scales, float* out,
                                     int64_t n, int64_t k, int64_t groupSize,
                                     cudaStream_t stream) {
  const int threads = 256;
  const int64_t total = n * (k / 2);
  const int blocks = static_cast<int>((total + threads - 1) / threads);
  mxfp4DequantizeKernel<<<blocks, threads, 0, stream>>>(packed, scales, out, n, k, groupSize);
}

// MXFP8 dequantize on the GPU. value: [rows, hiddenDim] uint8 (E4M3),
// scales: UE8M0 bytes in the layout selected by layoutCode (0 linear, 1 128x4, 2 8x4).
extern "C" void launchMxfp8Dequantize(const uint8_t* value, const uint8_t* scales, float* out,
                                     int64_t rows, int64_t hiddenDim, int layoutCode,
                                     cudaStream_t stream) {
  const int threads = 256;
  const int64_t total = rows * hiddenDim;
  const int blocks = static_cast<int>((total + threads - 1) / threads);
  mxfp8DequantizeKernel<<<blocks, threads, 0, stream>>>(value, scales, out, rows, hiddenDim,
                                                       hiddenDim / 32, layoutCode);
}

// dtypeCode: 0=fp32, 1=fp16, 2=bf16
extern "C" void launchFp4Dequantize(const uint8_t* in, const uint8_t* scales, void* out, int M, int K,
                         bool isNvfp4, int dtypeCode, float globalScale,
                         cudaStream_t stream) {
  const int threads = 256;
  dim3 block(threads);
  dim3 grid((K + threads - 1) / threads, M);

#define FP4_DEQUANT(OUT, NV) \
  fp4DequantizeKernel<OUT, NV><<<grid, block, 0, stream>>>( \
      in, scales, static_cast<OUT*>(out), M, K, globalScale)

  if (isNvfp4) {
    switch (dtypeCode) {
      case 0: FP4_DEQUANT(float, true); break;
      case 1: FP4_DEQUANT(half, true); break;
      default: FP4_DEQUANT(__nv_bfloat16, true); break;
    }
  } else {
    switch (dtypeCode) {
      case 0: FP4_DEQUANT(float, false); break;
      case 1: FP4_DEQUANT(half, false); break;
      default: FP4_DEQUANT(__nv_bfloat16, false); break;
    }
  }
#undef FP4_DEQUANT
}
