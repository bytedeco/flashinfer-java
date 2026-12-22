package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:526 (function). */
public final class accumulateOneshotRanks implements ai.flashinfer.NativeMappable {
    private final long address;
    public accumulateOneshotRanks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:526 */
    public static native void comm_trtllm_mnnvl_allreduce_accumulateOneshotRanks();
}
