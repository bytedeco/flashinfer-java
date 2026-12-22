package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:37 (function). */
public final class mma_f8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_f8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:37 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_mma_f8();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:39 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_mma_f8();
}
