package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm120.h:48 (function). */
public final class dispatchNVFP4xNVFP4GemmClusterShapeSm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchNVFP4xNVFP4GemmClusterShapeSm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm120.h:48 */
    public static native void gemm_fp4_gemm_cutlass_template_sm120_dispatchNVFP4xNVFP4GemmClusterShapeSm120();
}
