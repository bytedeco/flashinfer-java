package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2329 (function). */
public final class epi_store_pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public epi_store_pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2329 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_epi_store_pipeline();
}
