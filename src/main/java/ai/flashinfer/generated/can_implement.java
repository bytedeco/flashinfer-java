package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:134 (function). */
public final class can_implement implements ai.flashinfer.NativeMappable {
    private final long address;
    public can_implement(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/sm100_mla.hpp:134 */
    public static native void attention_blackwell_device_sm100_mla_can_implement();
    /** attention/blackwell/device/fmha.hpp:82 */
    public static native void attention_blackwell_device_fmha_can_implement();
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:174 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_can_implement();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:450 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_can_implement();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:152 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_can_implement();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:84 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_can_implement();
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:195 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_mainloop_tma_warpspecialized_can_implement();
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:194 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_mainloop_warpspecialized_can_implement();
    /** gemm/fp8_gemm_template_sm100.h:91 */
    public static native void gemm_fp8_gemm_template_sm100_can_implement();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:846 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_can_implement();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2076 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_can_implement_2();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:334 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_can_implement();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:728 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_can_implement();
}
