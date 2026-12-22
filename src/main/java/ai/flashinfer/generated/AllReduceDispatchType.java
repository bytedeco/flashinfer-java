package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1676 (function). */
public final class AllReduceDispatchType implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceDispatchType(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1676 */
    public static native void comm_trtllm_allreduce_AllReduceDispatchType();
}
