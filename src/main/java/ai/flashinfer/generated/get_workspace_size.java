package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:145 (function). */
public final class get_workspace_size implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_workspace_size(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:145 */
    public static native void attention_blackwell_device_sm100_mla_get_workspace_size();
    /** attention/blackwell/device/fmha.hpp:91 */
    public static native void attention_blackwell_device_fmha_get_workspace_size();
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:169 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_get_workspace_size();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:429 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_get_workspace_size();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:147 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_get_workspace_size();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:71 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_get_workspace_size();
    /** gemm/fp8_gemm_template_sm100.h:96 */
    public static native void gemm_fp8_gemm_template_sm100_get_workspace_size();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2096 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_get_workspace_size();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:320 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_get_workspace_size();
}
