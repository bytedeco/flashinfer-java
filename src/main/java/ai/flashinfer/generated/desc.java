package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:366 (function). */
public final class desc implements ai.flashinfer.NativeMappable {
    private final long address;
    public desc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:366 */
    public static native void gemm_bmm_fp8_desc();
    /** gemm/bmm_fp8.cuh:404 */
    public static native void gemm_bmm_fp8_desc_2();
    /** gemm/bmm_fp8.cuh:436 */
    public static native void gemm_bmm_fp8_desc_3();
    /** gemm/mm_bf16_cublaslt.cuh:90 */
    public static native void gemm_mm_bf16_cublaslt_desc();
    /** gemm/mm_bf16_cublaslt.cuh:126 */
    public static native void gemm_mm_bf16_cublaslt_desc_2();
}
