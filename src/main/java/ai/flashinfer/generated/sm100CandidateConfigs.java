package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_cutlass_template.h:196 (function). */
public final class sm100CandidateConfigs implements ai.flashinfer.NativeMappable {
    private final long address;
    public sm100CandidateConfigs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_cutlass_template.h:196 */
    public static native void gemm_mxfp8_gemm_cutlass_template_sm100CandidateConfigs();
    /** gemm/fp4_gemm_cutlass_template_sm103.h:369 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_sm100CandidateConfigs();
    /** gemm/fp4_gemm_cutlass_template.h:195 */
    public static native void gemm_fp4_gemm_cutlass_template_sm100CandidateConfigs();
}
