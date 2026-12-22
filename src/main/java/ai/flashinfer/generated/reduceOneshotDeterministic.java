package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:553 (function). */
public final class reduceOneshotDeterministic implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceOneshotDeterministic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:553 */
    public static native void comm_trtllm_mnnvl_allreduce_reduceOneshotDeterministic();
}
