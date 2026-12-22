package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:914 (function). */
public final class remove_neg_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public remove_neg_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:914 */
    public static native void comm_trtllm_moe_allreduce_fusion_remove_neg_zero();
    /** comm/trtllm_allreduce.cuh:234 */
    public static native void comm_trtllm_allreduce_remove_neg_zero();
    /** comm/trtllm_allreduce_fusion.cuh:1574 */
    public static native void comm_trtllm_allreduce_fusion_remove_neg_zero();
}
