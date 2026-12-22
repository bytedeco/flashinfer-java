package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_template_sm100.h:223 (function). */
public final class workspace_size_for_tactic implements ai.flashinfer.NativeMappable {
    private final long address;
    public workspace_size_for_tactic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:223 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm100_workspace_size_for_tactic();
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:668 */
    public static native void gemm_nvfp4_svdquant_gemm_template_sm120_workspace_size_for_tactic();
}
