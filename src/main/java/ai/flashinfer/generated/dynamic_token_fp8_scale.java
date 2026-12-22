package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1467 (function). */
public final class dynamic_token_fp8_scale implements ai.flashinfer.NativeMappable {
    private final long address;
    public dynamic_token_fp8_scale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1467 */
    public static native void comm_trtllm_allreduce_fusion_dynamic_token_fp8_scale();
}
