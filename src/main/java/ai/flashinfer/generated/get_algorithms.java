package ai.flashinfer.generated;

/** Generated from gemm/mm_bf16_cublaslt.cuh:87 (function). */
public final class get_algorithms implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_algorithms(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_bf16_cublaslt.cuh:87 */
    public static native void gemm_mm_bf16_cublaslt_get_algorithms();
}
