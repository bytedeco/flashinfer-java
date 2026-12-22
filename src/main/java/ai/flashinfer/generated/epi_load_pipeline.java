package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2323 (function). */
public final class epi_load_pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public epi_load_pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2323 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_epi_load_pipeline();
}
