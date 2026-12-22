#!/usr/bin/env bash
# Regenerate the committed Java API inventory from the pinned FlashInfer
# public headers under native/include/flashinfer/include/flashinfer.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRC="$ROOT/native/include/flashinfer/include/flashinfer"
OUT="$ROOT/src/main/java/ai/flashinfer/generated"
MANIFEST="$ROOT/target/api-inventory.json"
mkdir -p "$OUT" "$ROOT/target"
g++ -std=c++17 -O2 -o "$ROOT/target/generate_api_inventory" "$ROOT/tools/generate_api_inventory.cpp"
"$ROOT/target/generate_api_inventory" "$SRC" "$OUT" "$MANIFEST"
