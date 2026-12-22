package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1630 (function). */
public final class AllReduceDispatchMemcpy implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceDispatchMemcpy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1630 */
    public static native void comm_trtllm_allreduce_AllReduceDispatchMemcpy();
}
