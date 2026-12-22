package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:840 (function). */
public final class applyForLanePrefiltered implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyForLanePrefiltered(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:840 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyForLanePrefiltered();
}
