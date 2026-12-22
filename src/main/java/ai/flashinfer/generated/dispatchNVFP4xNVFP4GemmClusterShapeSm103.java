package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:176 (function). */
public final class dispatchNVFP4xNVFP4GemmClusterShapeSm103 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchNVFP4xNVFP4GemmClusterShapeSm103(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:176 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_dispatchNVFP4xNVFP4GemmClusterShapeSm103();
}
