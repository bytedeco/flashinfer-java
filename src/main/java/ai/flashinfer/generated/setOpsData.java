package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:595 (function). */
public final class setOpsData implements ai.flashinfer.NativeMappable {
    private final long address;
    public setOpsData(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:595 */
    public static native void trtllm_fused_moe_runner_setOpsData();
}
