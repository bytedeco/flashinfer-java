package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_sm100.cuh:303 (function). */
public final class cvt_quant_get_sf_out_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt_quant_get_sf_out_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:303 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_cvt_quant_get_sf_out_offset();
    /** norm/fused_dit_layernorm.cuh:260 */
    public static native void norm_fused_dit_layernorm_cvt_quant_get_sf_out_offset();
}
