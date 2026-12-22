package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:175 (function). */
public final class mma_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:175 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_mma_bf16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:219 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_mma_bf16();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:208 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_mma_bf16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:175 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_mma_bf16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:175 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_mma_bf16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:46 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_mma_bf16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:48 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_mma_bf16();
    /** fused_moe/bf16_moe_decode_sm103.cuh:285 */
    public static native void fused_moe_bf16_moe_decode_sm103_mma_bf16();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1690 */
    public static native void fused_moe_bf16_moe_decode_sm103_mma_bf16_2();
}
