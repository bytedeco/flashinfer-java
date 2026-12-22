package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:54 (function). */
public final class fp8x4_to_bf16x4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x4_to_bf16x4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:54 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_fp8x4_to_bf16x4();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:56 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_fp8x4_to_bf16x4();
}
