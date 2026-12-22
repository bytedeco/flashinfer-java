package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:130 (class). */
public final class alignas implements ai.flashinfer.NativeMappable {
    private final long address;
    public alignas(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long block_phase();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long local_expert_idx();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long m_block_idx();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long n_block_idx();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long pool_block_idx();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long valid_m();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long shape_n();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long shape_k();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long oriLen();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long sum();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long len();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long p();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long previousLen();
    /** comm/pcie_ipc_all_reduce.cuh:130 */
    public static native void comm_pcie_ipc_all_reduce_alignas();
    /** comm/rdma_moe_alltoall/gin_local_partial.cuh:9 */
    public static native void comm_rdma_moe_alltoall_gin_local_partial_alignas();
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:25 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_prefill_fp8_alignas();
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:21 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_fp8_splitkv_decode_alignas();
    /** attention/blackwell/plan.cuh:21 */
    public static native void attention_blackwell_plan_alignas();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:340 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_alignas();
    /** megamoe/detail/ptx.cuh:57 */
    public static native void megamoe_detail_ptx_alignas();
    /** megamoe/scheduler.cuh:290 */
    public static native void megamoe_scheduler_alignas();
    /** air_top_p.cuh:51 */
    public static native void air_top_p_alignas();
    /** fused_moe/bf16_moe_decode_sm103.cuh:114 */
    public static native void fused_moe_bf16_moe_decode_sm103_alignas();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1560 */
    public static native void fused_moe_bf16_moe_decode_sm103_alignas_2();
    /** mamba/common.cuh:41 */
    public static native void mamba_common_alignas();
}
