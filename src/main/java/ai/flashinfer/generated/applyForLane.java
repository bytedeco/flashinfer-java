package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:877 (function). */
public final class applyForLane implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyForLane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:877 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyForLane();
}
