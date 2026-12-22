package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1651 (function). */
public final class index_helper implements ai.flashinfer.NativeMappable {
    private final long address;
    public index_helper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1651 */
    public static native void comm_trtllm_allreduce_fusion_index_helper();
    /** comm/trtllm_allreduce_fusion.cuh:1730 */
    public static native void comm_trtllm_allreduce_fusion_index_helper_2();
}
