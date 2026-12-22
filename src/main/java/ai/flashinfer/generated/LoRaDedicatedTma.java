package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:732 (class). */
public final class LoRaDedicatedTma implements ai.flashinfer.NativeMappable {
    private final long address;
    public LoRaDedicatedTma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long tma_load_d_dedicated();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long tma_load_l1_dedicated();
}
