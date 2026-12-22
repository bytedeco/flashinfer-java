package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1713 (function). */
public final class getTllmFmhaKernels implements ai.flashinfer.NativeMappable {
    private final long address;
    public getTllmFmhaKernels(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1713 */
    public static native void trtllm_fmha_fmhaKernels_getTllmFmhaKernels();
}
