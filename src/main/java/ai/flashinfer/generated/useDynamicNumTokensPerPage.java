package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:674 (function). */
public final class useDynamicNumTokensPerPage implements ai.flashinfer.NativeMappable {
    private final long address;
    public useDynamicNumTokensPerPage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:674 */
    public static native void trtllm_fmha_fmhaKernels_useDynamicNumTokensPerPage();
}
