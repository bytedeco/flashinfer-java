package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:180 (function). */
public final class get_block_shape implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_block_shape(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:180 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_get_block_shape();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:445 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_get_block_shape();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:160 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_get_block_shape();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:82 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_get_block_shape();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2156 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_get_block_shape();
}
