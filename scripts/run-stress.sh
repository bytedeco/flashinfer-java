#!/usr/bin/env bash
# GPU stress suite for the packaged FlashInfer Java release.
# Usage: scripts/run-stress.sh [modelDir] [maxNewTokens] [workers]
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
MODEL="${1:-/home/muller/models/Qwen3-0.6B}"
MAX_TOKENS="${2:-8}"
WORKERS="${3:-1}"

# Ensure the staged native library exists before running Maven tests.
if [ ! -f "$ROOT/native/lib/linux-x86_64/libflashinfer_java.so" ]; then
  echo "Native library is not staged. Run scripts/build_native.sh first." >&2
  exit 1
fi

# LD_LIBRARY_PATH must include the JavaCPP PyTorch/CUDA cache and tvm-ffi so
# libflashinfer_java.so resolves libtorch/libc10/libcudart/libtvm_ffi symbols.
TORCH_CACHE="$HOME/.javacpp/cache/pytorch-2.15.0-1.5.14-linux-x86_64-gpu.jar/org/bytedeco/pytorch/linux-x86_64-gpu"
CUDA_CACHE="$HOME/.javacpp/cache/cuda-13.5-9.29-1.5.14-linux-x86_64.jar/org/bytedeco/cuda/linux-x86_64"
TVM_LIB="$(python3 -c 'import tvm_ffi, os; print(os.path.join(os.path.dirname(tvm_ffi.__file__), "lib"))' 2>/dev/null || true)"
export LD_LIBRARY_PATH="${TORCH_CACHE}:${CUDA_CACHE}:${TVM_LIB}:${LD_LIBRARY_PATH:-}"

mvn -f "$ROOT/pom.xml" -q test-compile
CP="$(mvn -o -q -f "$ROOT/java/pom.xml" dependency:build-classpath -Dmdep.outputFile=/dev/stdout | tail -1)"
CP="$ROOT/java/target/classes:$ROOT/java/target/test-classes:$CP"

echo "=== NativeSmokeTest ==="
JAVA_OPTS="${JAVA_OPTS:--XX:TieredStopAtLevel=1}"
java $JAVA_OPTS -cp "$CP" NativeSmokeTest
echo "=== UpstreamKernelBench ==="
java $JAVA_OPTS -cp "$CP" UpstreamKernelBench
echo "=== QwenStressTest ($MODEL, tokens=$MAX_TOKENS, workers=$WORKERS) ==="
java $JAVA_OPTS -cp "$CP" QwenStressTest "$MODEL" "$MAX_TOKENS" "$WORKERS"
