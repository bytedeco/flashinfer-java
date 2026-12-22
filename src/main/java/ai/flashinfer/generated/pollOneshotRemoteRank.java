package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:478 (function). */
public final class pollOneshotRemoteRank implements ai.flashinfer.NativeMappable {
    private final long address;
    public pollOneshotRemoteRank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:478 */
    public static native void comm_trtllm_mnnvl_allreduce_pollOneshotRemoteRank();
}
