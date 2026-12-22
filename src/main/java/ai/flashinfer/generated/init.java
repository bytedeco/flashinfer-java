package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:666 (function). */
public final class init implements ai.flashinfer.NativeMappable {
    private final long address;
    public init(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:666 */
    public static native void comm_allreduce_fusion_ws2_specialized_init();
    /** attention/state.cuh:36 */
    public static native void attention_state_init();
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:54 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_init();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:92 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_init();
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:226 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_resources_init_2();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:188 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_init();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:307 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_init_2();
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:351 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_init_3();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:151 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_init();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:49 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_init();
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:70 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_init_2();
    /** trtllm/common/reduceKernelUtils.cuh:330 */
    public static native void trtllm_common_reduceKernelUtils_init();
    /** trtllm/common/reduceKernelUtils.cuh:359 */
    public static native void trtllm_common_reduceKernelUtils_init_2();
}
