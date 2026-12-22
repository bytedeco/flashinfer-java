package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:214 (function). */
public final class initRoutingExpandedIdxPadding implements ai.flashinfer.NativeMappable {
    private final long address;
    public initRoutingExpandedIdxPadding(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:214 */
    public static native void trtllm_fused_moe_RoutingKernel_initRoutingExpandedIdxPadding();
}
