package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:291 (class). */
public final class FP4Converter implements ai.flashinfer.NativeMappable {
    private final long address;
    public FP4Converter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long vecMax();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long fp8SFVal();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long tmp();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long vecMax_2();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long fp8SFVal_2();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long tmp_2();
}
