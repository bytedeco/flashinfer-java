package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:454 (function). */
public final class reduceTopKPrefilteredForLane implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceTopKPrefilteredForLane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:454 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduceTopKPrefilteredForLane();
}
