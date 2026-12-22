package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:306 (function). */
public final class grid_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public grid_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:306 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_grid_barrier();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:303 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_grid_barrier();
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:164 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_grid_barrier();
}
