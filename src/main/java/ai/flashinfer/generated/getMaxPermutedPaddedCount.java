package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:141 (function). */
public final class getMaxPermutedPaddedCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public getMaxPermutedPaddedCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:141 */
    public static native void trtllm_fused_moe_runner_getMaxPermutedPaddedCount();
}
