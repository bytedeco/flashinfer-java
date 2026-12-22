package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:765 (function). */
public final class vec_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public vec_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:765 */
    public static native void comm_trtllm_moe_allreduce_fusion_vec_add();
    /** comm/trtllm_allreduce.cuh:270 */
    public static native void comm_trtllm_allreduce_vec_add();
    /** comm/trtllm_allreduce_fusion.cuh:963 */
    public static native void comm_trtllm_allreduce_fusion_vec_add();
}
