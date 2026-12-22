package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:922 (function). */
public final class set_neg_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_neg_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:922 */
    public static native void comm_trtllm_moe_allreduce_fusion_set_neg_zero();
    /** comm/trtllm_allreduce.cuh:242 */
    public static native void comm_trtllm_allreduce_set_neg_zero();
    /** comm/trtllm_allreduce_fusion.cuh:1582 */
    public static native void comm_trtllm_allreduce_fusion_set_neg_zero();
}
