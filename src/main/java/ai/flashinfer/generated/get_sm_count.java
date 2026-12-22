package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:929 (function). */
public final class get_sm_count implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_sm_count(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:929 */
    public static native void comm_trtllm_moe_allreduce_fusion_get_sm_count();
    /** comm/trtllm_allreduce_fusion.cuh:1790 */
    public static native void comm_trtllm_allreduce_fusion_get_sm_count();
}
