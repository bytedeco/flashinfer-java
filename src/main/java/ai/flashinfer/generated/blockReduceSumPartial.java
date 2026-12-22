package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:751 (function). */
public final class blockReduceSumPartial implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceSumPartial(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:751 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceSumPartial();
}
