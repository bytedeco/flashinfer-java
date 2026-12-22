package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1567 (function). */
public final class AllReduceNormDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceNormDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1567 */
    public static native void comm_trtllm_allreduce_AllReduceNormDispatch();
}
