package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:107 (function). */
public final class mbarrier_expect implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_expect(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:107 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_mbarrier_expect();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:104 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_mbarrier_expect();
}
