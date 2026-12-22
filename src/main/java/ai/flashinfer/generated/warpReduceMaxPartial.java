package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:655 (function). */
public final class warpReduceMaxPartial implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceMaxPartial(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:655 */
    public static native void comm_trtllm_mnnvl_allreduce_warpReduceMaxPartial();
}
