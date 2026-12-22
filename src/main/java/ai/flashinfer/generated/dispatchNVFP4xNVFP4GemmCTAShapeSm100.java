package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:245 (function). */
public final class dispatchNVFP4xNVFP4GemmCTAShapeSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchNVFP4xNVFP4GemmCTAShapeSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:245 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_dispatchNVFP4xNVFP4GemmCTAShapeSm100();
    /** gemm/fp4_gemm_cutlass_template.h:106 */
    public static native void gemm_fp4_gemm_cutlass_template_dispatchNVFP4xNVFP4GemmCTAShapeSm100();
}
