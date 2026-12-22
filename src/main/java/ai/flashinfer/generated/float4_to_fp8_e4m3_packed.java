package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:193 (function). */
public final class float4_to_fp8_e4m3_packed implements ai.flashinfer.NativeMappable {
    private final long address;
    public float4_to_fp8_e4m3_packed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:193 */
    public static native void norm_fused_qk_rmsnorm_rope_float4_to_fp8_e4m3_packed();
}
