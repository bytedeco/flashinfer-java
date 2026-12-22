package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:117 (function). */
public final class dot16_mode implements ai.flashinfer.NativeMappable {
    private final long address;
    public dot16_mode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:117 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_dot16_mode();
}
