package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:196 (function). */
public final class initRoutingTilePadding implements ai.flashinfer.NativeMappable {
    private final long address;
    public initRoutingTilePadding(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:196 */
    public static native void trtllm_fused_moe_RoutingKernel_initRoutingTilePadding();
}
