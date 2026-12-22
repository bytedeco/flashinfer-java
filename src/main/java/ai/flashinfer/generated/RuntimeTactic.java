package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm100.h:154 (class). */
public final class RuntimeTactic implements ai.flashinfer.NativeMappable {
    private final long address;
    public RuntimeTactic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm100.h. */
    public native long kernel_shape();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm100.h. */
    public native long cluster_shape();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_template_sm100.h. */
    public native long cluster_shape_fallback();
}
