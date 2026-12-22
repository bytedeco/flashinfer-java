package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_cutlass_template_sm120.h:143 (function). */
public final class dispatchToArch implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchToArch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:143 */
    public static native void gemm_mxfp8_gemm_cutlass_template_sm120_dispatchToArch();
    /** gemm/bf16_gemm_cutlass_template.h:92 */
    public static native void gemm_bf16_gemm_cutlass_template_dispatchToArch();
    /** gemm/fp8_gemm_cutlass_template.h:97 */
    public static native void gemm_fp8_gemm_cutlass_template_dispatchToArch();
    /** gemm/fp4_gemm_cutlass.h:80 */
    public static native void gemm_fp4_gemm_cutlass_dispatchToArch();
    /** gemm/mxfp8_gemm_cutlass.h:78 */
    public static native void gemm_mxfp8_gemm_cutlass_dispatchToArch();
}
