package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:599 (function). */
public final class prefetch_fc2_b implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_fc2_b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:599 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_prefetch_fc2_b();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:607 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_prefetch_fc2_b();
}
