package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:110 (class). */
public final class Sm120LoRaOverlapEpilogue implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm120LoRaOverlapEpilogue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:427 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_Sm120LoRaOverlapEpilogue();
}
