package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:717 (function). */
public final class blockReduceMaxFull implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceMaxFull(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:717 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceMaxFull();
}
