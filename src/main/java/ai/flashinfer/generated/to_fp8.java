package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:32 (function). */
public final class to_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public to_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:32 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_to_fp8();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:34 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_to_fp8();
}
