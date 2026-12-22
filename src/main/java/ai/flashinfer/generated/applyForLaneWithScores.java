package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:601 (function). */
public final class applyForLaneWithScores implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyForLaneWithScores(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:601 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyForLaneWithScores();
}
