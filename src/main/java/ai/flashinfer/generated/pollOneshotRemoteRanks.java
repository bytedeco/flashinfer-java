package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:494 (function). */
public final class pollOneshotRemoteRanks implements ai.flashinfer.NativeMappable {
    private final long address;
    public pollOneshotRemoteRanks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:494 */
    public static native void comm_trtllm_mnnvl_allreduce_pollOneshotRemoteRanks();
}
