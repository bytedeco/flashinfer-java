package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:34 (function). */
public final class q implements ai.flashinfer.NativeMappable {
    private final long address;
    public q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:34 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_q();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:36 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_q();
}
