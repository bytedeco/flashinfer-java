package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:545 (function). */
public final class reduceTopKForLane implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceTopKForLane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:545 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduceTopKForLane();
}
