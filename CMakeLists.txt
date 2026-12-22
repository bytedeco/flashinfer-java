cmake_minimum_required(VERSION 3.20)
project(flashinfer_java LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 20)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_POSITION_INDEPENDENT_CODE ON)
if(NOT CMAKE_BUILD_TYPE)
  set(CMAKE_BUILD_TYPE Release)
endif()

# CUDA is optional at CMake configuration time so the same source tree can be
# inspected/built on macOS without NVIDIA toolkits. When available, the CUDA
# translation unit is compiled by nvcc and linked into the one native .so/.dylib.
find_package(CUDAToolkit QUIET)
if(CUDAToolkit_FOUND)
  enable_language(CUDA)
  set(CMAKE_CUDA_STANDARD 20)
  set(CMAKE_CUDA_ARCHITECTURES "75;80;86;89;90" CACHE STRING "FlashInfer Java CUDA architectures")
  add_library(flashinfer_java SHARED
    src/main/cpp/flashinfer_bridge.cu
    src/main/cpp/flashinfer_jni.cpp
    src/main/cpp/qwen/json.cpp
    src/main/cpp/qwen/tokenizer.cpp
    src/main/cpp/qwen/model.cpp
    src/main/cpp/qwen/qwen_c_api.cpp
    src/main/cpp/qwen/flashinfer_attention.cu
    src/main/cpp/qwen/cutlass_alignment.cu
    src/main/cpp/qwen/cutlass_alignment_jni.cpp
    src/main/cpp/flashinfer_single_decode.cu
    src/main/cpp/fp4_quantize.cu
    src/main/cpp/moe_bgmv_inst.cu
    src/main/cpp/moe_bgmv_dispatch.cu
    src/main/cpp/flashinfer_python_api_jni.cpp
    src/main/cpp/flashinfer_ops_jni.cpp
    src/main/cpp/flashinfer_ops_classes_jni.cpp
    src/main/cpp/upstream_dispatch.cu
    ${FLASHINFER_UPSTREAM_SOURCES})
  set_source_files_properties(src/main/cpp/flashinfer_jni.cpp PROPERTIES LANGUAGE CUDA)
  set_source_files_properties(src/main/cpp/flashinfer_python_api_jni.cpp PROPERTIES LANGUAGE CUDA)
  set_source_files_properties(src/main/cpp/flashinfer_ops_jni.cpp PROPERTIES LANGUAGE CUDA)
  set_source_files_properties(src/main/cpp/flashinfer_ops_classes_jni.cpp PROPERTIES LANGUAGE CUDA)
  set_source_files_properties(src/main/cpp/qwen/flashinfer_attention.cu PROPERTIES LANGUAGE CUDA)
  target_include_directories(flashinfer_java PRIVATE ${CUDAToolkit_INCLUDE_DIRS}
    ${CMAKE_CURRENT_SOURCE_DIR}/../cutlass-src/include)
  target_link_libraries(flashinfer_java PRIVATE CUDA::cudart)
  target_compile_definitions(flashinfer_java PRIVATE FLASHINFER_JAVA_CUDA=1)
else()
  add_library(flashinfer_java SHARED
    src/main/cpp/flashinfer_bridge.cu
    src/main/cpp/flashinfer_jni.cpp
    src/main/cpp/qwen/json.cpp
    src/main/cpp/qwen/tokenizer.cpp
    src/main/cpp/qwen/model.cpp
    src/main/cpp/qwen/qwen_c_api.cpp
    src/main/cpp/qwen/flashinfer_attention.cu
    src/main/cpp/flashinfer_single_decode.cu
    src/main/cpp/fp4_quantize.cu
    src/main/cpp/moe_bgmv_inst.cu
    src/main/cpp/moe_bgmv_dispatch.cu
    src/main/cpp/flashinfer_python_api_jni.cpp
    src/main/cpp/flashinfer_ops_jni.cpp
    src/main/cpp/flashinfer_ops_classes_jni.cpp)
  set_source_files_properties(src/main/cpp/flashinfer_bridge.cu PROPERTIES LANGUAGE CXX)
  set_source_files_properties(src/main/cpp/flashinfer_python_api_jni.cpp PROPERTIES LANGUAGE CXX)
  set_source_files_properties(src/main/cpp/flashinfer_ops_jni.cpp PROPERTIES LANGUAGE CXX)
  set_source_files_properties(src/main/cpp/flashinfer_ops_classes_jni.cpp PROPERTIES LANGUAGE CXX)
endif()

# libtorch: the Qwen inference path. Point TORCH_ROOT (or CMAKE_PREFIX_PATH) at
# a libtorch distribution, e.g. -DTORCH_ROOT=/home/muller/libtorch/libtorch.
set(TORCH_ROOT "$ENV{TORCH_ROOT}" CACHE PATH "libtorch installation prefix")
if(NOT TORCH_ROOT)
  set(TORCH_ROOT "/home/muller/libtorch/libtorch" CACHE PATH "libtorch installation prefix" FORCE)
endif()
if(EXISTS "${TORCH_ROOT}/share/cmake/Torch/TorchConfig.cmake")
  list(APPEND CMAKE_PREFIX_PATH "${TORCH_ROOT}")
  find_package(Torch REQUIRED)
  if(FLASHINFER_SHARED_TORCH)
    # Build against headers only. At runtime the JavaCPP PyTorch natives loaded in
    # the same JVM provide libtorch/libc10 symbols, avoiding duplicate C10 hooks.
    target_include_directories(flashinfer_java PRIVATE ${TORCH_INCLUDE_DIRS})
    target_link_libraries(flashinfer_java PRIVATE CUDA::cudart
      ${TORCH_ROOT}/lib/libtorch.so
      ${TORCH_ROOT}/lib/libtorch_cpu.so
      ${TORCH_ROOT}/lib/libc10.so
      ${TORCH_ROOT}/lib/libtorch_cuda.so
      ${TORCH_ROOT}/lib/libc10_cuda.so)
    set_target_properties(flashinfer_java PROPERTIES
      BUILD_RPATH "${TORCH_ROOT}/lib"
      INSTALL_RPATH "${TORCH_ROOT}/lib")
    target_compile_definitions(flashinfer_java PRIVATE FLASHINFER_JAVA_TORCH=1 FLASHINFER_SHARED_TORCH=1)
    target_compile_definitions(flashinfer_java PRIVATE ENABLE_BF16=1 ENABLE_FP8=1)
    if(EXISTS "${TORCH_ROOT}/lib/libtorch_cuda.so")
      target_compile_definitions(flashinfer_java PRIVATE FLASHINFER_JAVA_TORCH_CUDA=1)
    endif()
    message(STATUS "libtorch headers at ${TORCH_ROOT} (runtime shared with JavaCPP PyTorch)")
  else()
    target_link_libraries(flashinfer_java PRIVATE torch torch_cpu "${TORCH_LIBRARIES}")
    target_compile_definitions(flashinfer_java PRIVATE FLASHINFER_JAVA_TORCH=1)
    if(EXISTS "${TORCH_ROOT}/lib/libtorch_cuda.so")
      target_link_libraries(flashinfer_java PRIVATE torch_cuda)
      target_compile_definitions(flashinfer_java PRIVATE FLASHINFER_JAVA_TORCH_CUDA=1)
    endif()
    message(STATUS "libtorch found at ${TORCH_ROOT}")
  endif()
else()
  message(WARNING "libtorch not found at TORCH_ROOT=${TORCH_ROOT}; Qwen inference will be unavailable")
endif()

target_include_directories(flashinfer_java PRIVATE
  "${CMAKE_CURRENT_SOURCE_DIR}/src/main/cpp"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/include"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/bgmv_moe"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/3rdparty/cutlass/include"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/3rdparty/cutlass/tools/util/include"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/3rdparty/cccl"
  "${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/3rdparty/spdlog/include"
  "${TVM_FFI_ROOT}/include")

# Upstream FlashInfer C++ translation units (real .cu files, not re-implementations)
# that are portable to the local architecture and get linked into this same .so.
set(FLASHINFER_UPSTREAM_SOURCES
  ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/norm.cu
  ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/page.cu
  ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/sampling.cu
  ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/trtllm_sage_quant.cu
  ${CMAKE_CURRENT_SOURCE_DIR}/../flashinfer/csrc/mm_bf16_cublaslt.cu
  CACHE STRING "Upstream FlashInfer .cu sources to compile into libflashinfer_java")

# tvm-ffi provides TensorView, the tensor ABI the upstream kernels are written against.
set(TVM_FFI_ROOT "/tmp/qvac-pin-site/tvm_ffi" CACHE PATH "tvm-ffi installation prefix")
if(EXISTS "${TVM_FFI_ROOT}/lib/libtvm_ffi.so")
  target_link_libraries(flashinfer_java PRIVATE "${TVM_FFI_ROOT}/lib/libtvm_ffi.so")
  set_target_properties(flashinfer_java PROPERTIES
    BUILD_RPATH "${TVM_FFI_ROOT}/lib"
    INSTALL_RPATH "${TVM_FFI_ROOT}/lib")
endif()

find_package(JNI QUIET)
if(JNI_FOUND)
  target_include_directories(flashinfer_java PRIVATE ${JNI_INCLUDE_DIRS})
endif()

# HuggingFace tokenizers C ABI (optional): the C++ wrapper in
# src/main/cpp/qwen/hf_tokenizer.cpp is compiled only when the header and the
# shared library are found. Point NB_TOKENIZERS_ROOT at the integration root.
set(NB_TOKENIZERS_ROOT "${CMAKE_CURRENT_SOURCE_DIR}/../integrations/tokenizers/upstream/tokenizers"
    CACHE PATH "HuggingFace tokenizers C ABI root")
set(NB_TOKENIZERS_LIB_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../nativebridge/integrations/tokenizers/java-bindings/build"
    CACHE PATH "Directory containing libtokenizers_jni.so")
# The HuggingFace tokenizers dependency is intentionally not linked here:
# applications already depend on org.bytedeco:tokenizers and supply it separately.
message(STATUS "tokenizers: external dependency, not linked into libflashinfer_java")

install(TARGETS flashinfer_java LIBRARY DESTINATION lib)
