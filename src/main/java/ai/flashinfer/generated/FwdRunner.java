package ai.flashinfer.generated;

/** Generated from attention/blackwell/fmha_cutlass_sm100.cuh:39 (class). */
public final class FwdRunner implements ai.flashinfer.NativeMappable {
    private final long address;
    public FwdRunner(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/fmha_cutlass_sm100.cuh. */
    public native long stride_Q();
    /** Mapped field from attention/blackwell/fmha_cutlass_sm100.cuh. */
    public native long stride_K();
    /** Mapped field from attention/blackwell/fmha_cutlass_sm100.cuh. */
    public native long stride_V();
    /** Mapped field from attention/blackwell/fmha_cutlass_sm100.cuh. */
    public native long stride_O();
    /** Mapped field from attention/blackwell/fmha_cutlass_sm100.cuh. */
    public native long stride_LSE();
}
