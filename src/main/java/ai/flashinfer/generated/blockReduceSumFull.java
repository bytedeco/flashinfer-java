package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:782 (function). */
public final class blockReduceSumFull implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceSumFull(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:782 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceSumFull();
}
