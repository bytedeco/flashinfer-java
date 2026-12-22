package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:949 (function). */
public final class getMaxNumExperts implements ai.flashinfer.NativeMappable {
    private final long address;
    public getMaxNumExperts(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:949 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_getMaxNumExperts();
}
