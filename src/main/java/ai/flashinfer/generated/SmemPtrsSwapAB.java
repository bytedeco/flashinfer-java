package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:297 (class). */
public final class SmemPtrsSwapAB implements ai.flashinfer.NativeMappable {
    private final long address;
    public SmemPtrsSwapAB(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh. */
    public native long s();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh. */
    public native long s_2();
}
