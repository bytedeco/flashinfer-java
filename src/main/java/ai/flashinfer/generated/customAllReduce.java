package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1702 (function). */
public final class customAllReduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public customAllReduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1702 */
    public static native void comm_trtllm_allreduce_customAllReduce();
}
