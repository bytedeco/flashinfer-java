package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:821 (function). */
public final class layernorm_mode implements ai.flashinfer.NativeMappable {
    private final long address;
    public layernorm_mode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:821 */
    public static native void norm_fused_dit_layernorm_layernorm_mode();
}
