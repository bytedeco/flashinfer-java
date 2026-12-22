package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:238 (function). */
public final class getBf16QFp8KvTransformMode implements ai.flashinfer.NativeMappable {
    private final long address;
    public getBf16QFp8KvTransformMode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:238 */
    public static native void trtllm_fmha_fmhaKernels_getBf16QFp8KvTransformMode();
}
