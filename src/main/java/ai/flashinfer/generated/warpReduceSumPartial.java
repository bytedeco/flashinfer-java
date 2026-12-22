package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:670 (function). */
public final class warpReduceSumPartial implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceSumPartial(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:670 */
    public static native void comm_trtllm_mnnvl_allreduce_warpReduceSumPartial();
}
