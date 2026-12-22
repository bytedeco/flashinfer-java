package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:517 (function). */
public final class meta_fused_layernorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public meta_fused_layernorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:517 */
    public static native void norm_fused_dit_layernorm_meta_fused_layernorm();
}
