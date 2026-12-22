package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:69 (function). */
public final class rsqrtf implements ai.flashinfer.NativeMappable {
    private final long address;
    public rsqrtf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:69 */
    public static native void norm_fused_dit_layernorm_rsqrtf();
}
