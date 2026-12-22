package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:50 (function). */
public final class __uint_as_float implements ai.flashinfer.NativeMappable {
    private final long address;
    public __uint_as_float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:50 */
    public static native void comm_trtllm_allreduce_fusion___uint_as_float();
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:89 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_common___uint_as_float();
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:95 */
    public static native void fused_moe_fused_moe_w4a16_mxfp4_latent_sm90_kernels___uint_as_float();
    /** math.cuh:100 */
    public static native void math___uint_as_float();
    /** norm/ln_silu_headers.cuh:329 */
    public static native void norm_ln_silu_headers___uint_as_float();
    /** quantization.cuh:56 */
    public static native void quantization___uint_as_float();
    /** topk_common.cuh:43 */
    public static native void topk_common___uint_as_float();
}
