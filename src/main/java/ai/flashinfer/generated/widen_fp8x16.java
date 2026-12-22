package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:72 (function). */
public final class widen_fp8x16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public widen_fp8x16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:72 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_prefill_flat_widen_fp8x16();
}
