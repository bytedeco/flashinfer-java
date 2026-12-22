package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:377 (function). */
public final class reciprocal_approximate_ftz implements ai.flashinfer.NativeMappable {
    private final long address;
    public reciprocal_approximate_ftz(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:377 */
    public static native void comm_trtllm_moe_allreduce_fusion_reciprocal_approximate_ftz();
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:17 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_reciprocal_approximate_ftz();
    /** comm/trtllm_allreduce_fusion.cuh:430 */
    public static native void comm_trtllm_allreduce_fusion_reciprocal_approximate_ftz();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:181 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_reciprocal_approximate_ftz();
    /** experimental/resserve/quant_utils.cuh:128 */
    public static native void experimental_resserve_quant_utils_reciprocal_approximate_ftz();
    /** norm/fused_dit_layernorm.cuh:232 */
    public static native void norm_fused_dit_layernorm_reciprocal_approximate_ftz();
}
