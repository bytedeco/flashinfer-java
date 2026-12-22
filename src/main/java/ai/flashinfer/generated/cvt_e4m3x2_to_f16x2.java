package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:41 (function). */
public final class cvt_e4m3x2_to_f16x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_e4m3x2_to_f16x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:41 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_cvt_e4m3x2_to_f16x2();
}
