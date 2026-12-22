package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:580 (function). */
public final class bf16_fc2_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16_fc2_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:580 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_bf16_fc2_barrier();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:587 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_bf16_fc2_barrier();
}
