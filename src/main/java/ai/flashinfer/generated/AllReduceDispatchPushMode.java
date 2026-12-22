package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1645 (function). */
public final class AllReduceDispatchPushMode implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceDispatchPushMode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1645 */
    public static native void comm_trtllm_allreduce_AllReduceDispatchPushMode();
}
