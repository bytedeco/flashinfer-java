package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:710 (function). */
public final class computeCtaAndClusterConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public computeCtaAndClusterConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:710 */
    public static native void trtllm_fmha_fmhaKernels_computeCtaAndClusterConfig();
}
