package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:80 (function). */
public final class warp_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:80 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_warp_max();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:188 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_warp_max();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:26 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_warp_max();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:28 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_warp_max();
}
