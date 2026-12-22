package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1587 (function). */
public final class AllReduceDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1587 */
    public static native void comm_trtllm_allreduce_AllReduceDispatch();
}
