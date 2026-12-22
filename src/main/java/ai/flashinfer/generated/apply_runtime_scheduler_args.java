package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm120.h:644 (function). */
public final class apply_runtime_scheduler_args implements ai.flashinfer.NativeMappable {
    private final long address;
    public apply_runtime_scheduler_args(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:644 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm120_apply_runtime_scheduler_args();
}
