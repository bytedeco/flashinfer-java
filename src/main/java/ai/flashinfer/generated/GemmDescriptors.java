package ai.flashinfer.generated;

/** Generated from gemm/mm_bf16_cublaslt.cuh:56 (class). */
public final class GemmDescriptors implements ai.flashinfer.NativeMappable {
    private final long address;
    public GemmDescriptors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/mm_bf16_cublaslt.cuh. */
    public native long matmul_desc();
    /** Mapped field from gemm/mm_bf16_cublaslt.cuh. */
    public native long a_layout();
    /** Mapped field from gemm/mm_bf16_cublaslt.cuh. */
    public native long b_layout();
    /** Mapped field from gemm/mm_bf16_cublaslt.cuh. */
    public native long d_layout();
}
