package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass.h:33 (function). */
public final class output implements ai.flashinfer.NativeMappable {
    private final long address;
    public output(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass.h:33 */
    public static native void gemm_fp4_gemm_cutlass_output();
    /** gemm/mxfp8_gemm_cutlass.h:33 */
    public static native void gemm_mxfp8_gemm_cutlass_output();
}
