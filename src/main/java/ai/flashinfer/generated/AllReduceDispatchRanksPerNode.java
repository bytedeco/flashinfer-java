package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1662 (function). */
public final class AllReduceDispatchRanksPerNode implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceDispatchRanksPerNode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1662 */
    public static native void comm_trtllm_allreduce_AllReduceDispatchRanksPerNode();
}
