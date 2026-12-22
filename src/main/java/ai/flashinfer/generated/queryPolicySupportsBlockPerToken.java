package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1295 (function). */
public final class queryPolicySupportsBlockPerToken implements ai.flashinfer.NativeMappable {
    private final long address;
    public queryPolicySupportsBlockPerToken(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1295 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_queryPolicySupportsBlockPerToken();
}
