package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunner.cuh:24 (class). */
public final class TllmGenFmhaRunner implements ai.flashinfer.NativeMappable {
    private final long address;
    public TllmGenFmhaRunner(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/fmhaRunner.cuh. */
    public native long mSM();
    /** trtllm/fmha/fmhaRunner.cuh:28 */
    public static native void trtllm_fmha_fmhaRunner_TllmGenFmhaRunner();
    /** trtllm/fmha/fmhaRunner.cuh:58 */
    public static native void trtllm_fmha_fmhaRunner_TllmGenFmhaRunner_2();
}
