package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/cp_async.cuh:54 (function). */
public final class cp_async_commit implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_commit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:54 */
    public static native void attention_sparse_mla_sm120_arch_cp_async_cp_async_commit();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2242 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_cp_async_commit();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:464 */
    public static native void megamoe_sm120_mxfp4_mega_moe_cp_async_commit();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:95 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_cp_async_commit();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:92 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_cp_async_commit();
}
