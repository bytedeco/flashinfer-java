package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:65 (function). */
public final class frsqrt implements ai.flashinfer.NativeMappable {
    private final long address;
    public frsqrt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:65 */
    public static native void norm_fused_dit_layernorm_frsqrt();
}
