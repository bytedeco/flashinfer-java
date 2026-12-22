package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:343 (function). */
public final class mbarrier_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:343 */
    public static native void megamoe_detail_ptx_mbarrier_wait();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:115 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_mbarrier_wait();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:112 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_mbarrier_wait();
}
