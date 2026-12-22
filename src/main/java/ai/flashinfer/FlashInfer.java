package ai.flashinfer;

import java.lang.ref.Cleaner;
import java.util.Locale;

/** Native FlashInfer attention bridge. */
public final class FlashInfer implements AutoCloseable {
    private static final Cleaner CLEANER = Cleaner.create();

    static {
        loadNativeLibrary();
    }

    private long handle;
    private final Cleaner.Cleanable cleanable;

    public FlashInfer() {
        this.handle = nativeCreate();
        this.cleanable = CLEANER.register(this, new NativeHandle(handle));
    }

    public static String version() { return nativeVersion(); }
    public static boolean cudaAvailable() { return nativeCudaAvailable(); }
    public static long attentionCudaLaunches() { return nativeAttentionCudaLaunches(); }
    public static void resetAttentionCounters() { nativeResetAttentionCounters(); }
    public static boolean isSupported() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return os.contains("linux") && cudaAvailable();
    }

    public float[] attention(float[] query, float[] key, float[] value,
                             int qLen, int kvLen, int numHeads, int headDim,
                             boolean causal, int device) {
        return nativeAttention(query, key, value, qLen, kvLen, numHeads, headDim, causal, device);
    }

    /**
     * Mirrors Python {@code flashinfer.single_decode_with_kv_cache(q, k, v)}.
     * The JavaCPP tensors must be contiguous CUDA tensors:
     * q [num_qo_heads, head_dim], k/v [kv_len, num_kv_heads, head_dim].
     */
    public static void singleDecodeWithKvCache(
            org.bytedeco.pytorch.Tensor q,
            org.bytedeco.pytorch.Tensor k,
            org.bytedeco.pytorch.Tensor v,
            org.bytedeco.pytorch.Tensor output,
            int kvLen, int qoHeads, int kvHeads, int headDim) {
        nativeSingleDecodeWithKvCacheTensor(q, k, v, output,
                kvLen, qoHeads, kvHeads, headDim);
    }

    /** Mirrors the Python example with CUDA fp16 tensors created by the native bridge. */
    public static long[] singleDecodeBenchmark(int qoHeads, int headDim, int kvLen, int iterations) {
        if (!cudaAvailable()) throw new IllegalStateException("CUDA is not available");
        return nativeSingleDecodeBenchmark(qoHeads, headDim, kvLen, iterations);
    }

    public float[] attention(float[] query, float[] key, float[] value,
                             int qLen, int kvLen, int numHeads, int headDim) {
        return attention(query, key, value, qLen, kvLen, numHeads, headDim, true, 0);
    }

    public long address() { return handle; }

    @Override
    public void close() {
        if (handle != 0L) {
            cleanable.clean();
            handle = 0L;
        }
    }

    private static final class NativeHandle implements Runnable {
        private long address;
        NativeHandle(long address) { this.address = address; }
        @Override public void run() {
            if (address != 0L) {
                nativeDestroy(address);
                address = 0L;
            }
        }
    }

    private static void loadNativeLibrary() {
        NativeLibrary.load();
    }

    private static native long nativeCreate();
    private static native void nativeDestroy(long handle);
    private static native String nativeVersion();
    private static native boolean nativeCudaAvailable();
    private static native void nativeSingleDecodeWithKvCacheTensor(
            org.bytedeco.pytorch.Tensor q,
            org.bytedeco.pytorch.Tensor k,
            org.bytedeco.pytorch.Tensor v,
            org.bytedeco.pytorch.Tensor output,
            int kvLen, int qoHeads, int kvHeads, int headDim);
    private static native long[] nativeSingleDecodeBenchmark(int qoHeads, int headDim, int kvLen, int iterations);
    private static native long nativeAttentionCudaLaunches();
    private static native void nativeResetAttentionCounters();
    private static native float[] nativeAttention(float[] q, float[] k, float[] v,
                                                  int qLen, int kvLen, int numHeads, int headDim,
                                                  boolean causal, int device);
}
