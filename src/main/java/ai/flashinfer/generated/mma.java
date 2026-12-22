package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:527 (function). */
public final class mma implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:527 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_mainloop_mma();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1357 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_mma();
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:232 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_mainloop_tma_warpspecialized_mma();
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:231 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_mainloop_warpspecialized_mma();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1455 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_mma();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:1195 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_mma();
}
