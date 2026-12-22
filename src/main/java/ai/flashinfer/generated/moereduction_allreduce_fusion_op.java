package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:1210 (function). */
public final class moereduction_allreduce_fusion_op implements ai.flashinfer.NativeMappable {
    private final long address;
    public moereduction_allreduce_fusion_op(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:1210 */
    public static native void comm_trtllm_moe_allreduce_fusion_moereduction_allreduce_fusion_op();
}
