package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:100 (class). */
public final class CuBlasLtMatrixLayout implements ai.flashinfer.NativeMappable {
    private final long address;
    public CuBlasLtMatrixLayout(long address) { this.address = address; }
    @Override public long address() { return address; }
}
