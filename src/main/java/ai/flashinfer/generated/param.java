package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:808 (function). */
public final class param implements ai.flashinfer.NativeMappable {
    private final long address;
    public param(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:808 */
    public static native void norm_fused_dit_layernorm_param();
}
