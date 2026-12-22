package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:38 (function). */
public final class lda implements ai.flashinfer.NativeMappable {
    private final long address;
    public lda(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:38 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_fx103_lda();
    /** fused_moe/bf16_moe_decode_sm103.cuh:311 */
    public static native void fused_moe_bf16_moe_decode_sm103_lda();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1707 */
    public static native void fused_moe_bf16_moe_decode_sm103_lda_2();
}
