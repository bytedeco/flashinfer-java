package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:58 (function). */
public final class fmaf_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public fmaf_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:58 */
    public static native void norm_fused_dit_layernorm_fmaf_rn();
}
