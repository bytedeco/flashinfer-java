package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:989 (function). */
public final class comm implements ai.flashinfer.NativeMappable {
    private final long address;
    public comm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:989 */
    public static native void comm_trtllm_moe_allreduce_fusion_comm();
    /** comm/trtllm_moe_allreduce_fusion.cuh:1298 */
    public static native void comm_trtllm_moe_allreduce_fusion_comm_2();
    /** comm/trtllm_allreduce_fusion.cuh:1675 */
    public static native void comm_trtllm_allreduce_fusion_comm();
    /** comm/trtllm_allreduce_fusion.cuh:1743 */
    public static native void comm_trtllm_allreduce_fusion_comm_2();
}
