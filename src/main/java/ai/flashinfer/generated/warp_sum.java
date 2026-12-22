package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:81 (function). */
public final class warp_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:81 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_warp_sum();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:189 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_warp_sum();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1419 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_warp_sum();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1466 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_warp_sum();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:133 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_warp_sum();
    /** top_p_renorm_specialized.cuh:136 */
    public static native void top_p_renorm_specialized_warp_sum();
}
