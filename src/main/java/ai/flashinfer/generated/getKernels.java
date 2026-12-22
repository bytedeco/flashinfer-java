package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1636 (function). */
public final class getKernels implements ai.flashinfer.NativeMappable {
    private final long address;
    public getKernels(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1636 */
    public static native void trtllm_fmha_fmhaKernels_getKernels();
}
