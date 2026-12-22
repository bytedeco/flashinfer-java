package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:45 (function). */
public final class unpack_bf16x16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack_bf16x16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:45 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_unpack_bf16x16();
}
