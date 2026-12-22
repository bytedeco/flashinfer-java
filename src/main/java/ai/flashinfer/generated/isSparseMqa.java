package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:405 (function). */
public final class isSparseMqa implements ai.flashinfer.NativeMappable {
    private final long address;
    public isSparseMqa(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunnerParams.h:405 */
    public static native void trtllm_fmha_fmhaRunnerParams_isSparseMqa();
}
