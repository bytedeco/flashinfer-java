package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:64 (function). */
public final class dot16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dot16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:64 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_dot16();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:121 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_dot16_2();
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:772 */
    public static native void fused_moe_fused_moe_w4a16_mxfp4_latent_sm90_kernels_dot16();
}
