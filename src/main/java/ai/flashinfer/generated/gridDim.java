package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingCustomPolicy.cuh:1141 (function). */
public final class gridDim implements ai.flashinfer.NativeMappable {
    private final long address;
    public gridDim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1141 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_gridDim();
    /** norm/fused_qk_rmsnorm_rope.cuh:731 */
    public static native void norm_fused_qk_rmsnorm_rope_gridDim();
}
