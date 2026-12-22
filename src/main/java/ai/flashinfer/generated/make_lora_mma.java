package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:136 (function). */
public final class make_lora_mma implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_lora_mma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:136 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_make_lora_mma();
}
