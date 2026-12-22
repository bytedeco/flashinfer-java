package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm120.h:431 (function). */
public final class kernel_is_streamk_sm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public kernel_is_streamk_sm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:431 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm120_kernel_is_streamk_sm120();
}
