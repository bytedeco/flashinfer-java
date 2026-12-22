package ai.flashinfer.generated;

/** Generated from gemm/bf16_gemm_cutlass_template.h:53 (function). */
public final class dispatchGemmClusterShapeSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchGemmClusterShapeSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bf16_gemm_cutlass_template.h:53 */
    public static native void gemm_bf16_gemm_cutlass_template_dispatchGemmClusterShapeSm100();
    /** gemm/fp8_gemm_cutlass_template.h:57 */
    public static native void gemm_fp8_gemm_cutlass_template_dispatchGemmClusterShapeSm100();
}
