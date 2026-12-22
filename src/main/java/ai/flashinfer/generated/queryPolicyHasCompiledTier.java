package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1312 (function). */
public final class queryPolicyHasCompiledTier implements ai.flashinfer.NativeMappable {
    private final long address;
    public queryPolicyHasCompiledTier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1312 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_queryPolicyHasCompiledTier();
}
