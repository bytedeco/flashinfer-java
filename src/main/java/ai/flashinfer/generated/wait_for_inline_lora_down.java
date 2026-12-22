package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:989 (function). */
public final class wait_for_inline_lora_down implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_for_inline_lora_down(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:989 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_wait_for_inline_lora_down();
}
