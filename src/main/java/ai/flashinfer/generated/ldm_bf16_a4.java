package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:77 (function). */
public final class ldm_bf16_a4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldm_bf16_a4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:77 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_ldm_bf16_a4();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:649 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_ldm_bf16_a4();
}
