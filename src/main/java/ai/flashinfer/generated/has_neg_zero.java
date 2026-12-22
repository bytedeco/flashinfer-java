package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:903 (function). */
public final class has_neg_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public has_neg_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:903 */
    public static native void comm_trtllm_moe_allreduce_fusion_has_neg_zero();
    /** comm/trtllm_allreduce.cuh:223 */
    public static native void comm_trtllm_allreduce_has_neg_zero();
    /** comm/mixed_comm_decl.cuh:182 */
    public static native void comm_mixed_comm_decl_has_neg_zero();
    /** comm/trtllm_allreduce_fusion.cuh:1563 */
    public static native void comm_trtllm_allreduce_fusion_has_neg_zero();
}
