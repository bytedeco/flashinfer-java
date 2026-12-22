package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2237 (function). */
public final class cp_async16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2237 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_cp_async16();
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:78 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_cp_async16();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:451 */
    public static native void megamoe_sm120_mxfp4_mega_moe_cp_async16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:89 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_cp_async16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:86 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_cp_async16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:85 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_cp_async16();
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:788 */
    public static native void fused_moe_fused_moe_w4a16_mxfp4_latent_sm90_kernels_cp_async16();
}
