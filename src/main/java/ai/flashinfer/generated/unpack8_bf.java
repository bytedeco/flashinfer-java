package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:739 (function). */
public final class unpack8_bf implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack8_bf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:739 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_unpack8_bf();
}
