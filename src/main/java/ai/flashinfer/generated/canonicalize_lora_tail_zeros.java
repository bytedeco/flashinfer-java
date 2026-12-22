package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:479 (function). */
public final class canonicalize_lora_tail_zeros implements ai.flashinfer.NativeMappable {
    private final long address;
    public canonicalize_lora_tail_zeros(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:479 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_canonicalize_lora_tail_zeros();
}
