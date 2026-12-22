#!/usr/bin/env bash
# Sanitize RUNPATH on staged native libraries so no absolute build-host paths
# are shipped. CUDA/LibTorch/tvm-ffi paths come from LD_LIBRARY_PATH at runtime
# (or JavaCPP PyTorch's native loader).
set -euo pipefail
LIB_DIR="${1:-$(cd "$(dirname "$0")/.." && pwd)/native/lib/linux-x86_64}"
command -v patchelf >/dev/null || { echo "patchelf required" >&2; exit 1; }
for f in "$LIB_DIR"/libflashinfer_java.so "$LIB_DIR"/nvcc/*.so; do
  [ -f "$f" ] || continue
  patchelf --set-rpath '$ORIGIN' "$f"
  echo "sanitized $f"
done
