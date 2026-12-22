package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/barrier.cuh:64 (function). */
public final class mbarrier_init implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_init(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/barrier.cuh:64 */
    public static native void attention_sparse_mla_sm120_arch_barrier_mbarrier_init();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:103 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_mbarrier_init();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:100 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_mbarrier_init();
}
