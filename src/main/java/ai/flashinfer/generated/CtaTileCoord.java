package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:1196 (class). */
public final class CtaTileCoord implements ai.flashinfer.NativeMappable {
    private final long address;
    public CtaTileCoord(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFB_tmp();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFB_tmp_2();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFB();
}
