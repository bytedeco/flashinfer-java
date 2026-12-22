package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:2031 (function). */
public final class allreduce_fusion_op implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_fusion_op(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:2031 */
    public static native void comm_trtllm_allreduce_fusion_allreduce_fusion_op();
}
