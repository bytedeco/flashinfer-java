package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm120.h:112 (function). */
public final class dispatchNVFP4xNVFP4GemmCTAShapeSm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchNVFP4xNVFP4GemmCTAShapeSm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm120.h:112 */
    public static native void gemm_fp4_gemm_cutlass_template_sm120_dispatchNVFP4xNVFP4GemmCTAShapeSm120();
}
