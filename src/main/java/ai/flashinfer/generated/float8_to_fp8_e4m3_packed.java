package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:225 (function). */
public final class float8_to_fp8_e4m3_packed implements ai.flashinfer.NativeMappable {
    private final long address;
    public float8_to_fp8_e4m3_packed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:225 */
    public static native void norm_fused_qk_rmsnorm_rope_float8_to_fp8_e4m3_packed();
}
