package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/prefill_launch.cuh:97 (function). */
public final class block implements ai.flashinfer.NativeMappable {
    private final long address;
    public block(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:97 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_block();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:128 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_block_2();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:155 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_block_3();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:182 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_block_4();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:217 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_block_5();
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:182 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_block();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:447 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_block();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:162 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_block();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:578 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_block();
    /** norm.cuh:1160 */
    public static native void norm_block();
    /** norm.cuh:1214 */
    public static native void norm_block_2();
    /** topk.cuh:3144 */
    public static native void topk_block();
    /** topk.cuh:3250 */
    public static native void topk_block_2();
    /** topk.cuh:3288 */
    public static native void topk_block_3();
    /** mamba/invoke_selective_state_update_mtp.cuh:149 */
    public static native void mamba_invoke_selective_state_update_mtp_block();
    /** mamba/invoke_selective_state_update_mtp.cuh:226 */
    public static native void mamba_invoke_selective_state_update_mtp_block_2();
    /** mamba/invoke_selective_state_update_mtp.cuh:320 */
    public static native void mamba_invoke_selective_state_update_mtp_block_3();
    /** mamba/kernel_selective_state_update_stp.cuh:1263 */
    public static native void mamba_kernel_selective_state_update_stp_block();
    /** mamba/kernel_selective_state_update_stp.cuh:1302 */
    public static native void mamba_kernel_selective_state_update_stp_block_2();
    /** mamba/kernel_selective_state_update_stp.cuh:1341 */
    public static native void mamba_kernel_selective_state_update_stp_block_3();
}
