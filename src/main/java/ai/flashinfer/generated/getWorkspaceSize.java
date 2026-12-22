package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_cutlass_template_sm120.h:97 (function). */
public final class getWorkspaceSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public getWorkspaceSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:97 */
    public static native void gemm_mxfp8_gemm_cutlass_template_sm120_getWorkspaceSize();
    /** gemm/bf16_gemm_cutlass.h:37 */
    public static native void gemm_bf16_gemm_cutlass_getWorkspaceSize();
    /** gemm/bf16_gemm_cutlass.h:52 */
    public static native void gemm_bf16_gemm_cutlass_getWorkspaceSize_2();
    /** gemm/fp8_gemm_cutlass.h:38 */
    public static native void gemm_fp8_gemm_cutlass_getWorkspaceSize();
    /** gemm/fp8_gemm_cutlass.h:53 */
    public static native void gemm_fp8_gemm_cutlass_getWorkspaceSize_2();
    /** gemm/fp4_gemm_cutlass.h:54 */
    public static native void gemm_fp4_gemm_cutlass_getWorkspaceSize();
    /** gemm/fp4_gemm_cutlass.h:75 */
    public static native void gemm_fp4_gemm_cutlass_getWorkspaceSize_2();
    /** gemm/mxfp8_gemm_cutlass.h:53 */
    public static native void gemm_mxfp8_gemm_cutlass_getWorkspaceSize();
    /** gemm/mxfp8_gemm_cutlass.h:73 */
    public static native void gemm_mxfp8_gemm_cutlass_getWorkspaceSize_2();
}
