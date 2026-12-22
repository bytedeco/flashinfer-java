package ai.flashinfer.generated;

/** Generated from fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:99 (function). */
public final class dot16_native_generic implements ai.flashinfer.NativeMappable {
    private final long address;
    public dot16_native_generic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:99 */
    public static native void fused_moe_specialized_fused_moe_fp8_blockscale_sm120_gemv_dot16_native_generic();
}
