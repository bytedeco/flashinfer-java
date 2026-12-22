package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaReduction.h:28 (function). */
public final class runFmhaReduction implements ai.flashinfer.NativeMappable {
    private final long address;
    public runFmhaReduction(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaReduction.h:28 */
    public static native void trtllm_fmha_fmhaReduction_runFmhaReduction();
}
