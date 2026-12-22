package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/config.hpp:48 (function). */
public final class advance implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/config.hpp:48 */
    public static native void comm_rdma_moe_alltoall_config_advance();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:94 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_advance();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:164 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_advance_2();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:238 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_advance_3();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:20 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_advance();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:68 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_advance_2();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:163 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_persistent_advance();
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem.cuh:148 */
    public static native void colonels_fused_moe_bf16_up_down_acc_sm100_gmem_advance();
}
