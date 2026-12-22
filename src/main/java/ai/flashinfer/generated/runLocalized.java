package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:579 (function). */
public final class runLocalized implements ai.flashinfer.NativeMappable {
    private final long address;
    public runLocalized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:579 */
    public static native void trtllm_fused_moe_runner_runLocalized();
}
