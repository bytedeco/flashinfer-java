package ai.flashinfer.generated;

/** Generated from attention/blackwell/fmha_cutlass_sm100.cuh:163 (function). */
public final class run_fmha_fwd implements ai.flashinfer.NativeMappable {
    private final long address;
    public run_fmha_fwd(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/fmha_cutlass_sm100.cuh:163 */
    public static native void attention_blackwell_fmha_cutlass_sm100_run_fmha_fwd();
}
