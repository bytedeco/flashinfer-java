package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:582 (function). */
public final class applyWithScores implements ai.flashinfer.NativeMappable {
    private final long address;
    public applyWithScores(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:582 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_applyWithScores();
}
