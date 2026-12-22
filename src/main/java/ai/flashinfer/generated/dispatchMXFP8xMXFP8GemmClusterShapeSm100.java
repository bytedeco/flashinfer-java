package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_cutlass_template.h:43 (function). */
public final class dispatchMXFP8xMXFP8GemmClusterShapeSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchMXFP8xMXFP8GemmClusterShapeSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_cutlass_template.h:43 */
    public static native void gemm_mxfp8_gemm_cutlass_template_dispatchMXFP8xMXFP8GemmClusterShapeSm100();
}
