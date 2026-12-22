package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:577 (function). */
public final class fitsMultiCtasKvScratch implements ai.flashinfer.NativeMappable {
    private final long address;
    public fitsMultiCtasKvScratch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:577 */
    public static native void trtllm_fmha_fmhaKernels_fitsMultiCtasKvScratch();
}
