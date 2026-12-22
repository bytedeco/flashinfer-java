package ai.flashinfer.nvcc;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/**
 * Directly binds the CUDA kernels implemented in {@code flashinfer_bridge.cu}.
 *
 * <p>JavaCPP's {@code linux-x86_64-cuda} properties select {@code nvcc} as the
 * native compiler and {@code .cu} as the generated source suffix, so the JNI
 * wrappers generated for this class are compiled by nvcc together with the
 * FlashInfer CUDA kernel source, producing one loadable shared library.
 *
 * <p>The class intentionally does not extend {@code Pointer}: JavaCPP would then
 * qualify the native calls with the class name, while the kernel entry points are
 * plain {@code extern "C"} functions.
 */
@Platform(include = {"flashinfer_bridge.cu"},
        includepath = {"src/main/cpp"},
        link = {"cudart"},
        library = "fi_bridge_nvcc")
public final class FlashInferBridgeKernel {
    static {
        Loader.load();
    }

    private FlashInferBridgeKernel() {}

    /** Runs attention on device when {@code device >= 0}, on CPU otherwise. Returns 0 on success. */
    @Name("fi_attention_forward")
    @NoException
    public static native int attentionForward(
            @Cast("const float*") float[] q,
            @Cast("const float*") float[] k,
            @Cast("const float*") float[] v,
            @Cast("float*") float[] o,
            int qLen, int kvLen, int heads, int headDim, int causal, int device);

    @Name("fi_attention_calls")
    public static native long attentionCalls();

    @Name("fi_attention_cuda_launches")
    public static native long attentionCudaLaunches();

    @Name("fi_attention_cpu_fallbacks")
    public static native long attentionCpuFallbacks();

    @Name("fi_attention_tokens")
    public static native long attentionTokens();

    @Name("fi_attention_reset_counters")
    public static native void attentionResetCounters();

    @Name("fi_cuda_available")
    public static native int cudaAvailable();

    @Name("fi_version")
    public static native String version();
}
