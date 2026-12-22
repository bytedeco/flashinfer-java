package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:530 (function). */
public final class isInHighExpertLaneOwnedTopKRange implements ai.flashinfer.NativeMappable {
    private final long address;
    public isInHighExpertLaneOwnedTopKRange(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:530 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_isInHighExpertLaneOwnedTopKRange();
}
