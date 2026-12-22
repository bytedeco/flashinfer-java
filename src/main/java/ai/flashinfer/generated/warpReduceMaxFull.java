package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:646 (function). */
public final class warpReduceMaxFull implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceMaxFull(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:646 */
    public static native void comm_trtllm_mnnvl_allreduce_warpReduceMaxFull();
}
