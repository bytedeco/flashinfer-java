package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1259 (function). */
public final class dispatchRoutingPolicy implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchRoutingPolicy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1259 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_dispatchRoutingPolicy();
}
