package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:37 (function). */
public final class fmul2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fmul2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:37 */
    public static native void norm_fused_dit_layernorm_fmul2();
    /** norm/fused_qk_rmsnorm_rope.cuh:238 */
    public static native void norm_fused_qk_rmsnorm_rope_fmul2();
    /** norm/fused_qk_rmsnorm_rope.cuh:266 */
    public static native void norm_fused_qk_rmsnorm_rope_fmul2_2();
}
