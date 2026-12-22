package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1283 (function). */
public final class queryDispatchedMaxExperts implements ai.flashinfer.NativeMappable {
    private final long address;
    public queryDispatchedMaxExperts(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1283 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_queryDispatchedMaxExperts();
}
