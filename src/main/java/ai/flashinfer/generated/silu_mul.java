package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:95 (function). */
public final class silu_mul implements ai.flashinfer.NativeMappable {
    private final long address;
    public silu_mul(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:95 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_silu_mul();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1713 */
    public static native void fused_moe_bf16_moe_decode_sm103_silu_mul();
}
