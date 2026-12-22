package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:408 (function). */
public final class setAttentionMaskType implements ai.flashinfer.NativeMappable {
    private final long address;
    public setAttentionMaskType(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunnerParams.h:408 */
    public static native void trtllm_fmha_fmhaRunnerParams_setAttentionMaskType();
}
