package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:322 (class). */
public final class SmemPtrs implements ai.flashinfer.NativeMappable {
    private final long address;
    public SmemPtrs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh. */
    public native long nullptr();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh. */
    public native long s();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh. */
    public native long s_2();
}
