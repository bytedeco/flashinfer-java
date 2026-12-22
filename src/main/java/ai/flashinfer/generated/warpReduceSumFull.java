package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:637 (function). */
public final class warpReduceSumFull implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceSumFull(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:637 */
    public static native void comm_trtllm_mnnvl_allreduce_warpReduceSumFull();
}
