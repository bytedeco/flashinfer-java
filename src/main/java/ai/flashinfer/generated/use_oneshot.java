package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:941 (function). */
public final class use_oneshot implements ai.flashinfer.NativeMappable {
    private final long address;
    public use_oneshot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:941 */
    public static native void comm_trtllm_moe_allreduce_fusion_use_oneshot();
    /** comm/trtllm_allreduce_fusion.cuh:1840 */
    public static native void comm_trtllm_allreduce_fusion_use_oneshot();
}
