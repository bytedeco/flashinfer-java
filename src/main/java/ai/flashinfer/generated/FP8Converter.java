package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:388 (class). */
public final class FP8Converter implements ai.flashinfer.NativeMappable {
    private final long address;
    public FP8Converter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long vecMax();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long fp8SFVal();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long tmpSFVal();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long vecMax_2();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long fp8SFVal_2();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long tmpSFVal_2();
}
