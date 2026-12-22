package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:185 (function). */
public final class topkSortBatcher implements ai.flashinfer.NativeMappable {
    private final long address;
    public topkSortBatcher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:185 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_topkSortBatcher();
}
