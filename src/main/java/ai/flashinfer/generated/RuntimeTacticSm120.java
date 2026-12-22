package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm120.h:443 (class). */
public final class RuntimeTacticSm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public RuntimeTacticSm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm120.h. */
    public native long kernel_id();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm120.h. */
    public native long splits();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm120.h. */
    public native long raster();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm120.h. */
    public native long swizzle();
}
