package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1137 (function). */
public final class blockDim implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockDim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1137 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_blockDim();
    /** norm/fused_qk_rmsnorm_rope.cuh:732 */
    public static native void norm_fused_qk_rmsnorm_rope_blockDim();
}
