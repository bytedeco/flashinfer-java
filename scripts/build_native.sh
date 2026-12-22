#!/usr/bin/env bash
# Build libflashinfer_java.so from the committed C++/CUDA bridge and pinned
# upstream FlashInfer headers, then stage it at native/lib/<classifier>/.
#
# Prerequisites (Linux x86_64 + NVIDIA):
#   - CUDA 13.2 toolkit, GCC 13, CMake 3.20+, JDK 17+
#   - libtorch 2.15.0+cu132
#   - tvm-ffi Python package (provides libtvm_ffi.so and tvm/ffi headers)
#   - upstream FlashInfer headers under native/include/flashinfer/ (committed)
#
# Usage: scripts/build_native.sh [TORCH_ROOT] [CUDA_ROOT] [TVM_FFI_ROOT] [BUILD_DIR]
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
TORCH_ROOT="${1:-/home/muller/下载/libtorch-2.15.0+cu132/libtorch}"
CUDA_ROOT="${2:-/home/muller/cuda-local/usr/local/cuda-13.2}"
TVM_FFI_ROOT="${3:-/home/muller/miniconda3/lib/python3.13/site-packages/tvm_ffi}"
BUILD_DIR="${4:-$ROOT/target/native-build}"

# The upstream headers are committed under native/include/flashinfer; point
# CMake's relative ../flashinfer/... include paths at them via a symlink in
# target/ so the source tree stays identical before and after packaging.
mkdir -p "$ROOT/target" "$BUILD_DIR"
ln -sfn "$ROOT/native/include" "$ROOT/target/flashinfer-link"
# CMake expects ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer and ../cutlass-src/include
# relative to the CMakeLists.txt directory; we pass a staged source copy instead.
STAGE="$ROOT/target/native-src"
rm -rf "$STAGE"
mkdir -p "$STAGE"
cp -a "$ROOT/CMakeLists.txt" "$ROOT/src" "$STAGE/"
mkdir -p "$STAGE/../flashinfer"
ln -sfn "$ROOT/native/include/flashinfer" "$STAGE/../flashinfer/include"
ln -sfn "$ROOT/native/include/flashinfer/csrc" "$STAGE/../flashinfer/csrc"
ln -sfn "$ROOT/native/include/flashinfer/3rdparty" "$STAGE/../flashinfer/3rdparty"
# When only public headers are available, upstream .cu sources are optional.
UPSTREAM=""
for f in norm.cu page.cu sampling.cu trtllm_sage_quant.cu mm_bf16_cublaslt.cu; do
  if [ -f "$STAGE/../flashinfer/csrc/$f" ]; then
    UPSTREAM="$UPSTREAM$STAGE/../flashinfer/csrc/$f;"
  fi
done

env -u CUDA_HOME -u CUDACXX -u CMAKE_CUDA_COMPILER \
  PATH="$CUDA_ROOT/bin:/usr/bin:/bin" \
  CC=/usr/bin/gcc-13 CXX=/usr/bin/g++-13 \
  cmake -S "$STAGE" -B "$BUILD_DIR" \
    -DCMAKE_CUDA_COMPILER="$CUDA_ROOT/bin/nvcc" \
    -DCUDAToolkit_ROOT="$CUDA_ROOT" \
    -DTORCH_ROOT="$TORCH_ROOT" \
    -DTVM_FFI_ROOT="$TVM_FFI_ROOT" \
    -DFLASHINFER_SHARED_TORCH=ON \
    -DCMAKE_BUILD_TYPE=Release \
    ${UPSTREAM:+-DFLASHINFER_UPSTREAM_SOURCES="${UPSTREAM%;}"}
cmake --build "$BUILD_DIR" --parallel 4

CLASSIFIER=linux-x86_64
mkdir -p "$ROOT/native/lib/$CLASSIFIER"
cp "$BUILD_DIR/libflashinfer_java.so" "$ROOT/native/lib/$CLASSIFIER/libflashinfer_java.so"
echo "staged $ROOT/native/lib/$CLASSIFIER/libflashinfer_java.so"
