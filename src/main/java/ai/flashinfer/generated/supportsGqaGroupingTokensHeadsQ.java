package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:258 (function). */
public final class supportsGqaGroupingTokensHeadsQ implements ai.flashinfer.NativeMappable {
    private final long address;
    public supportsGqaGroupingTokensHeadsQ(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:258 */
    public static native void trtllm_fmha_fmhaKernels_supportsGqaGroupingTokensHeadsQ();
}
