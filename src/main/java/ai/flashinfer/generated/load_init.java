package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:1131 (function). */
public final class load_init implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_init(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1131 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_load_init();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:848 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_load_init();
}
