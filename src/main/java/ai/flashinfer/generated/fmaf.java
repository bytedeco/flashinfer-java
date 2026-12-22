package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:62 (function). */
public final class fmaf implements ai.flashinfer.NativeMappable {
    private final long address;
    public fmaf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:62 */
    public static native void norm_fused_dit_layernorm_fmaf();
}
