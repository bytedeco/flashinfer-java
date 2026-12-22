package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:99 (function). */
public final class blk_escan implements ai.flashinfer.NativeMappable {
    private final long address;
    public blk_escan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:99 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_blk_escan();
}
