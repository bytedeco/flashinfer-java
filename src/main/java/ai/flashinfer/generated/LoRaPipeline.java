package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2299 (function). */
public final class LoRaPipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public LoRaPipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2299 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_LoRaPipeline();
}
