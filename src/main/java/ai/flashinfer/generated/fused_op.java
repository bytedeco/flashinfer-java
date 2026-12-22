package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:817 (function). */
public final class fused_op implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_op(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:817 */
    public static native void comm_trtllm_moe_allreduce_fusion_fused_op();
    /** comm/trtllm_allreduce_fusion.cuh:1674 */
    public static native void comm_trtllm_allreduce_fusion_fused_op();
    /** comm/trtllm_allreduce_fusion.cuh:1742 */
    public static native void comm_trtllm_allreduce_fusion_fused_op_2();
}
