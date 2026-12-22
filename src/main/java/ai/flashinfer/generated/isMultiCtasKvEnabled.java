package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:176 (function). */
public final class isMultiCtasKvEnabled implements ai.flashinfer.NativeMappable {
    private final long address;
    public isMultiCtasKvEnabled(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunnerParams.h:176 */
    public static native void trtllm_fmha_fmhaRunnerParams_isMultiCtasKvEnabled();
}
