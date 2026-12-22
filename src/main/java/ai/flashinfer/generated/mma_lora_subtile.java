package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:1725 (function). */
public final class mma_lora_subtile implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_lora_subtile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1725 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_mma_lora_subtile();
}
