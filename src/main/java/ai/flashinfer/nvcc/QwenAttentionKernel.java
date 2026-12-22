package ai.flashinfer.nvcc;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/**
 * Binds {@code qwen/flashinfer_attention.cu} and compiles it with nvcc through JavaCPP.
 *
 * <p>The source needs the LibTorch headers only for {@code at::cuda::getCurrentCUDAStream()}
 * and the scalar type constants, so the library links against the local libtorch.
 */
@Platform(include = {"qwen/flashinfer_attention.cu"},
        includepath = {"src/main/cpp", "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include",
                "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include/torch/csrc/api/include",
                "/home/muller/miniconda3/lib/python3.13/site-packages/torch/include",
                "/home/muller/cuda-local/usr/local/cuda-13.2/include"},
        linkpath = {"/home/muller/下载/libtorch-2.15.0+cu132/libtorch/lib",
                "/home/muller/cuda-local/usr/local/cuda-13.2/lib64"},
        link = {"cudart", "torch", "torch_cpu", "torch_cuda", "c10", "c10_cuda"},
        library = "fi_qwen_attention_nvcc")
public final class QwenAttentionKernel {
    static {
        Loader.load();
    }

    private QwenAttentionKernel() {}

    /** scalarType: 6 = float32, 15 = bfloat16 (ATen ScalarType values). */
    @Name("fi::qwen::launchFlashInferAttention")
    @NoException
    public static native void launchAttention(
            @Cast("void*") long q, @Cast("void*") long k,
            @Cast("void*") long v, @Cast("void*") long o,
            int qLen, int kvLen, int heads, int dim, int scalarType);
}
