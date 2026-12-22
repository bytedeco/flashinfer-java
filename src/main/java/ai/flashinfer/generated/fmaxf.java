package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:332 (function). */
public final class fmaxf implements ai.flashinfer.NativeMappable {
    private final long address;
    public fmaxf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:332 */
    public static native void comm_trtllm_moe_allreduce_fusion_fmaxf();
    /** comm/trtllm_allreduce_fusion.cuh:385 */
    public static native void comm_trtllm_allreduce_fusion_fmaxf();
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:82 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_common_fmaxf();
    /** attention/sparse_mla_sm120/arch/common.cuh:51 */
    public static native void attention_sparse_mla_sm120_arch_common_fmaxf();
    /** math.cuh:67 */
    public static native void math_fmaxf();
    /** trtllm/common/cudaTypeUtils.cuh:504 */
    public static native void trtllm_common_cudaTypeUtils_fmaxf();
    /** norm/ln_silu_headers.cuh:1501 */
    public static native void norm_ln_silu_headers_fmaxf();
    /** norm/ln_silu_headers.cuh:1550 */
    public static native void norm_ln_silu_headers_fmaxf_2();
}
