package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:170 (function). */
public final class isDynamicTokenSparseMla implements ai.flashinfer.NativeMappable {
    private final long address;
    public isDynamicTokenSparseMla(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunnerParams.h:170 */
    public static native void trtllm_fmha_fmhaRunnerParams_isDynamicTokenSparseMla();
}
