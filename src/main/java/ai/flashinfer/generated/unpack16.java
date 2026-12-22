package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:47 (function). */
public final class unpack16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:47 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_decode_kernel_unpack16();
}
