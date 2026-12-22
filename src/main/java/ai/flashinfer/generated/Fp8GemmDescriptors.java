package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:310 (class). */
public final class Fp8GemmDescriptors implements ai.flashinfer.NativeMappable {
    private final long address;
    public Fp8GemmDescriptors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long matmul_desc();
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long a_layout();
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long b_layout();
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long d_layout();
}
