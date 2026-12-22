package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:112 (function). */
public final class getMaxNumCtasInBatchDim implements ai.flashinfer.NativeMappable {
    private final long address;
    public getMaxNumCtasInBatchDim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:112 */
    public static native void trtllm_fused_moe_runner_getMaxNumCtasInBatchDim();
}
