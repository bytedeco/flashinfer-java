package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/cp_async.cuh:56 (function). */
public final class cp_async_wait_all implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_wait_all(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:56 */
    public static native void attention_sparse_mla_sm120_arch_cp_async_cp_async_wait_all();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:97 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_cp_async_wait_all();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:94 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_cp_async_wait_all();
}
