package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2305 (function). */
public final class grid implements ai.flashinfer.NativeMappable {
    private final long address;
    public grid(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2305 */
    public static native void comm_pcie_ipc_all_reduce_grid();
    /** comm/trtllm_mnnvl_allreduce.cuh:1286 */
    public static native void comm_trtllm_mnnvl_allreduce_grid();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:78 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:96 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid_2();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:127 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid_3();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:154 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid_4();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:181 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid_5();
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:216 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_grid_6();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:57 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_grid();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:124 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_grid_2();
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:87 */
    public static native void attention_blackwell_kernel_fmha_tile_scheduler_grid();
    /** attention/qsa_sparse_paged.cuh:886 */
    public static native void attention_qsa_sparse_paged_grid();
    /** attention/qsa_sparse_paged.cuh:892 */
    public static native void attention_qsa_sparse_paged_grid_2();
    /** attention/qsa_sparse_paged.cuh:903 */
    public static native void attention_qsa_sparse_paged_grid_3();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:581 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_grid();
    /** air_top_p.cuh:543 */
    public static native void air_top_p_grid();
    /** norm.cuh:1159 */
    public static native void norm_grid();
    /** norm.cuh:1213 */
    public static native void norm_grid_2();
    /** topk.cuh:3140 */
    public static native void topk_grid();
    /** topk.cuh:3246 */
    public static native void topk_grid_2();
    /** topk.cuh:3286 */
    public static native void topk_grid_3();
    /** mamba/invoke_selective_state_update_mtp.cuh:148 */
    public static native void mamba_invoke_selective_state_update_mtp_grid();
    /** mamba/invoke_selective_state_update_mtp.cuh:224 */
    public static native void mamba_invoke_selective_state_update_mtp_grid_2();
    /** mamba/invoke_selective_state_update_mtp.cuh:318 */
    public static native void mamba_invoke_selective_state_update_mtp_grid_3();
    /** mamba/kernel_selective_state_update_stp.cuh:1268 */
    public static native void mamba_kernel_selective_state_update_stp_grid();
    /** mamba/kernel_selective_state_update_stp.cuh:1275 */
    public static native void mamba_kernel_selective_state_update_stp_grid_2();
    /** mamba/kernel_selective_state_update_stp.cuh:1304 */
    public static native void mamba_kernel_selective_state_update_stp_grid_3();
    /** mamba/kernel_selective_state_update_stp.cuh:1343 */
    public static native void mamba_kernel_selective_state_update_stp_grid_4();
}
