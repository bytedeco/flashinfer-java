package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:584 (function). */
public final class prefetch_fc1_a implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_fc1_a(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:584 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_prefetch_fc1_a();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:591 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_prefetch_fc1_a();
}
