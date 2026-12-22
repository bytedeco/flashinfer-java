package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:62 (function). */
public final class fp8x2_to_bf16x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x2_to_bf16x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:62 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_fp8x2_to_bf16x2();
}
