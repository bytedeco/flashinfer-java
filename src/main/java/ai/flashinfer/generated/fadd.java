package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:51 (function). */
public final class fadd implements ai.flashinfer.NativeMappable {
    private final long address;
    public fadd(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:51 */
    public static native void norm_fused_dit_layernorm_fadd();
}
