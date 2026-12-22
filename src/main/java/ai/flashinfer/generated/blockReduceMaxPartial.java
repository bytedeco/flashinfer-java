package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:686 (function). */
public final class blockReduceMaxPartial implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceMaxPartial(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:686 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceMaxPartial();
}
