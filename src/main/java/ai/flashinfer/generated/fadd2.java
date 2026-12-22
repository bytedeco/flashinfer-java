package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:30 (function). */
public final class fadd2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fadd2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:30 */
    public static native void norm_fused_dit_layernorm_fadd2();
    /** norm/fused_qk_rmsnorm_rope.cuh:256 */
    public static native void norm_fused_qk_rmsnorm_rope_fadd2();
    /** norm/fused_qk_rmsnorm_rope.cuh:273 */
    public static native void norm_fused_qk_rmsnorm_rope_fadd2_2();
}
