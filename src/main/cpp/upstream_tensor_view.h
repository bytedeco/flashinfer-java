// Bridge from org.bytedeco.pytorch.Tensor (libtorch) to tvm::ffi::TensorView,
// the tensor ABI that upstream FlashInfer kernels are written against.
#pragma once

#include <torch/torch.h>

#include <tvm/ffi/container/tensor.h>

#include <dlpack/dlpack.h>

#include <cstdint>

namespace flashinfer_java {

inline DLDataType dlDtypeFromTorch(torch::ScalarType type) {
  switch (type) {
    case torch::kFloat16:
      return {kDLFloat, 16, 1};
    case torch::kBFloat16:
      return {kDLBfloat, 16, 1};
    case torch::kFloat32:
      return {kDLFloat, 32, 1};
    case torch::kFloat64:
      return {kDLFloat, 64, 1};
    case torch::kInt8:
      return {kDLInt, 8, 1};
    case torch::kUInt8:
      return {kDLUInt, 8, 1};
    case torch::kInt16:
      return {kDLInt, 16, 1};
    case torch::kInt32:
      return {kDLInt, 32, 1};
    case torch::kInt64:
      return {kDLInt, 64, 1};
    case torch::kBool:
      return {kDLBool, 8, 1};
    case torch::kFloat8_e4m3fn:
      return {kDLFloat8_e4m3fn, 8, 1};
    case torch::kFloat8_e5m2:
      return {kDLFloat8_e5m2, 8, 1};
    default:
      TORCH_CHECK(false, "unsupported dtype for TensorView bridge: ", type);
  }
}

// A TensorView is a non-owning view: the caller must keep `t` alive while the
// view is in use.
inline tvm::ffi::TensorView toTensorView(const torch::Tensor& t) {
  DLTensor dl;
  dl.data = t.data_ptr();
  dl.device = {kDLCUDA, t.get_device()};
  dl.ndim = static_cast<int32_t>(t.dim());
  dl.dtype = dlDtypeFromTorch(t.scalar_type());
  dl.shape = const_cast<int64_t*>(t.sizes().data());
  dl.strides = const_cast<int64_t*>(t.strides().data());
  dl.byte_offset = 0;
  return tvm::ffi::TensorView(&dl);
}

}  // namespace flashinfer_java
