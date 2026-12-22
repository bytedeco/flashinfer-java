package ai.flashinfer.nvcc;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/**
 * Binds {@code qwen/cutlass_alignment.cu}, which validates the CUTLASS lm_head GEMM against
 * PyTorch, and compiles it directly with nvcc through JavaCPP.
 */
@Platform(include = {"qwen/cutlass_alignment.cu"},
        includepath = {"src/main/cpp",
                "/home/muller/图片/javacpp-mini-torch-aws/cutlass-src/include",
                "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include",
                "/home/muller/下载/libtorch-2.15.0+cu132/libtorch/include/torch/csrc/api/include",
                "/home/muller/miniconda3/lib/python3.13/site-packages/torch/include",
                "/home/muller/cuda-local/usr/local/cuda-13.2/include"},
        linkpath = {"/home/muller/下载/libtorch-2.15.0+cu132/libtorch/lib",
                "/home/muller/cuda-local/usr/local/cuda-13.2/lib64"},
        link = {"cudart", "torch", "torch_cpu", "torch_cuda", "c10", "c10_cuda"},
        library = "fi_cutlass_alignment_nvcc")
public final class QwenCutlassAlignmentKernel {
    static {
        Loader.load();
    }

    private QwenCutlassAlignmentKernel() {}

    /** Returns the maximum absolute difference between the CUTLASS and PyTorch lm_head results. */
    @Name("fi::qwen::lmHeadLmHeadMaxError")
    public static native double lmHeadMaxError(@StdString String modelDir);
}
