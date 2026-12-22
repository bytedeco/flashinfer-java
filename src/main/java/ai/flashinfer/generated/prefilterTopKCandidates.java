package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:340 (function). */
public final class prefilterTopKCandidates implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefilterTopKCandidates(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:340 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_prefilterTopKCandidates();
}
