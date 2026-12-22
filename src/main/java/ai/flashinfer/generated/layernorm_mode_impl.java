package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:796 (function). */
public final class layernorm_mode_impl implements ai.flashinfer.NativeMappable {
    private final long address;
    public layernorm_mode_impl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:796 */
    public static native void norm_fused_dit_layernorm_layernorm_mode_impl();
}
