package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:130 (function). */
public final class tma_load_2d implements ai.flashinfer.NativeMappable {
    private final long address;
    public tma_load_2d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:130 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_tma_load_2d();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:127 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_tma_load_2d();
}
