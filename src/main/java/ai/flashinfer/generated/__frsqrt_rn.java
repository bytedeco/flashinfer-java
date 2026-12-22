package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:67 (function). */
public final class __frsqrt_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public __frsqrt_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:67 */
    public static native void norm_fused_dit_layernorm___frsqrt_rn();
}
