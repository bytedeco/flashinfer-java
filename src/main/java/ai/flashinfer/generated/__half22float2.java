package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:335 (function). */
public final class __half22float2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public __half22float2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:335 */
    public static native void comm_pcie_ipc_all_reduce___half22float2();
    /** comm/trtllm_moe_allreduce_fusion.cuh:55 */
    public static native void comm_trtllm_moe_allreduce_fusion___half22float2();
    /** comm/trtllm_allreduce_fusion.cuh:108 */
    public static native void comm_trtllm_allreduce_fusion___half22float2();
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:59 */
    public static native void attention_sparse_mla_sm120_compute_nvfp4_quantization___half22float2();
    /** experimental/resserve/quant_utils.cuh:166 */
    public static native void experimental_resserve_quant_utils___half22float2();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:97 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv___half22float2();
    /** trtllm/common/cudaTypeUtils.cuh:270 */
    public static native void trtllm_common_cudaTypeUtils___half22float2();
}
