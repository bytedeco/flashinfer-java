package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:107 (function). */
public final class dispatchNVFP4xNVFP4GemmClusterShapeSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchNVFP4xNVFP4GemmClusterShapeSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:107 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_dispatchNVFP4xNVFP4GemmClusterShapeSm100();
    /** gemm/fp4_gemm_cutlass_template.h:43 */
    public static native void gemm_fp4_gemm_cutlass_template_dispatchNVFP4xNVFP4GemmClusterShapeSm100();
}
