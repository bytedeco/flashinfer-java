package ai.flashinfer.nvcc;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/**
 * Binds {@code flashinfer_single_decode.cu}, an instantiation of FlashInfer's upstream
 * single-decode attention kernel, and compiles it directly with nvcc through JavaCPP.
 */
@Platform(include = {"flashinfer_single_decode.cu"},
        includepath = {"src/main/cpp",
                "/home/muller/图片/javacpp-mini-torch-aws/flashinfer/include",
                "/home/muller/图片/javacpp-mini-torch-aws/cutlass-src/include",
                "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include",
                "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include/torch/csrc/api/include",
                "/home/muller/miniconda3/lib/python3.13/site-packages/torch/include",
                "/home/muller/cuda-local/usr/local/cuda-13.2/include"},
        linkpath = {"/home/muller/下载/libtorch-2.15.0+cu132/libtorch/lib",
                "/home/muller/cuda-local/usr/local/cuda-13.2/lib64"},
        link = {"cudart", "torch", "torch_cpu", "torch_cuda", "c10", "c10_cuda"},
        library = "fi_single_decode_nvcc")
public final class FlashInferSingleDecodeKernel {
    static {
        Loader.load();
    }

    private FlashInferSingleDecodeKernel() {}

    /** scalarType: 1 = float16, headDim must be 128. */
    @Name("fi_single_decode_with_kv_cache")
    @NoException
    public static native void singleDecodeWithKvCache(
            @Cast("void*") long q, @Cast("void*") long k,
            @Cast("void*") long v, @Cast("void*") long o,
            int kvLen, int qoHeads, int kvHeads, int headDim, int scalarType);
}
