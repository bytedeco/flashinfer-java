#pragma once

// TVM-FFI compatibility shim for compiling FlashInfer's BGMV MoE kernels inside
// this project. Upstream instantiates the templates with TVM's `nv_half` /
// `nv_bfloat16` aliases; the kernels themselves only use them as element types,
// so mapping them onto the CUDA builtins keeps the kernel code unchanged.

#include <cuda_bf16.h>
#include <cuda_fp16.h>

using nv_half = half;
using nv_bfloat16 = __nv_bfloat16;
