package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:91 (function). */
public final class wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:91 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_tma_wait();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:84 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_wait();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:154 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_wait_2();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:228 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_wait_3();
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:31 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_prefill_schedule_wait();
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_gather.cuh:19 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_prefill_gather_wait();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:31 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_wait();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:53 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_wait_2();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:75 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_wait_3();
    /** colonels/fused_moe_helpers.cuh:1164 */
    public static native void colonels_fused_moe_helpers_wait();
}
