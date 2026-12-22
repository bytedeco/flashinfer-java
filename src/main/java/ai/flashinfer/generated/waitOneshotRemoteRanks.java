package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:536 (function). */
public final class waitOneshotRemoteRanks implements ai.flashinfer.NativeMappable {
    private final long address;
    public waitOneshotRemoteRanks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:536 */
    public static native void comm_trtllm_mnnvl_allreduce_waitOneshotRemoteRanks();
}
