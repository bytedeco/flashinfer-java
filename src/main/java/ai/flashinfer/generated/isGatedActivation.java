package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:229 (function). */
public final class isGatedActivation implements ai.flashinfer.NativeMappable {
    private final long address;
    public isGatedActivation(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:229 */
    public static native void trtllm_fused_moe_runner_isGatedActivation();
}
