package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass.h:32 (function). */
public final class inputs implements ai.flashinfer.NativeMappable {
    private final long address;
    public inputs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass.h:32 */
    public static native void gemm_fp4_gemm_cutlass_inputs();
    /** gemm/mxfp8_gemm_cutlass.h:32 */
    public static native void gemm_mxfp8_gemm_cutlass_inputs();
}
