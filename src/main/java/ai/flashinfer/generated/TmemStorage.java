package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:399 (class). */
public final class TmemStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public TmemStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long accumulators();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFB();
}
