package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm120.h:627 (function). */
public final class narrow_sf_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public narrow_sf_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:627 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm120_narrow_sf_layout();
}
