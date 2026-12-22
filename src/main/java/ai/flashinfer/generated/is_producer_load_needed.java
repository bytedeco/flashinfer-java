package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:117 (function). */
public final class is_producer_load_needed implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_producer_load_needed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:117 */
    public static native void gemm_fp8_gemm_template_sm100_is_producer_load_needed();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:431 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_is_producer_load_needed();
}
