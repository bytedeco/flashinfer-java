package ai.flashinfer.generated;

/** Generated from gemm/bf16_gemm_cutlass.h:56 (function). */
public final class getWorkspaceSizeImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public getWorkspaceSizeImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bf16_gemm_cutlass.h:56 */
    public static native void gemm_bf16_gemm_cutlass_getWorkspaceSizeImpl();
    /** gemm/fp8_gemm_cutlass.h:57 */
    public static native void gemm_fp8_gemm_cutlass_getWorkspaceSizeImpl();
    /** gemm/fp4_gemm_cutlass.h:84 */
    public static native void gemm_fp4_gemm_cutlass_getWorkspaceSizeImpl();
    /** gemm/mxfp8_gemm_cutlass.h:82 */
    public static native void gemm_mxfp8_gemm_cutlass_getWorkspaceSizeImpl();
}
