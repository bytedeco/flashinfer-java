package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:44 (function). */
public final class ffma2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ffma2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:44 */
    public static native void norm_fused_dit_layernorm_ffma2();
    /** norm/fused_qk_rmsnorm_rope.cuh:246 */
    public static native void norm_fused_qk_rmsnorm_rope_ffma2();
    /** norm/fused_qk_rmsnorm_rope.cuh:269 */
    public static native void norm_fused_qk_rmsnorm_rope_ffma2_2();
}
