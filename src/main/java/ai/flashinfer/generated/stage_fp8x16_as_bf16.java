package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:68 (function). */
public final class stage_fp8x16_as_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public stage_fp8x16_as_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:68 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_stage_fp8x16_as_bf16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:77 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_stage_fp8x16_as_bf16();
}
