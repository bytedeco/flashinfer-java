package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:362 (function). */
public final class arriveCounter implements ai.flashinfer.NativeMappable {
    private final long address;
    public arriveCounter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:362 */
    public static native void comm_trtllm_mnnvl_allreduce_arriveCounter();
}
