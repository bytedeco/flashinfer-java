// BGMV MoE kernel instantiation.
//
// Reuses FlashInfer's upstream kernel header unchanged
// (csrc/bgmv_moe/moe_bgmv_impl.cuh) and instantiates the same template set that
// upstream's moe_bgmv_fp16_fp16_fp16.cu does. Only the TVM-FFI tensor wrapper is
// replaced; the dispatch lives in flashinfer_ops_jni.cpp and takes torch tensors.

#include <cuda_bf16.h>
#include <cuda_fp16.h>

#include "tvm_ffi_compat.h"

#include "bgmv_moe/moe_bgmv_config.h"
#include "bgmv_moe/moe_bgmv_impl.cuh"

FOR_MOE_ALL_WIDE_NARROW(INST_MOE_BGMV_TWOSIDE, nv_half, nv_half, nv_half)
