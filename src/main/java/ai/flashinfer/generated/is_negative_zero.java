package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:874 (function). */
public final class is_negative_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_negative_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:874 */
    public static native void comm_trtllm_moe_allreduce_fusion_is_negative_zero();
    /** comm/trtllm_allreduce.cuh:194 */
    public static native void comm_trtllm_allreduce_is_negative_zero();
    /** comm/trtllm_allreduce_fusion.cuh:1534 */
    public static native void comm_trtllm_allreduce_fusion_is_negative_zero();
}
