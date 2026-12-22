package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:786 (function). */
public final class converter implements ai.flashinfer.NativeMappable {
    private final long address;
    public converter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:786 */
    public static native void norm_fused_dit_layernorm_converter();
}
