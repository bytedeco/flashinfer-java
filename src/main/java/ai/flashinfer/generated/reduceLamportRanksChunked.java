package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:574 (function). */
public final class reduceLamportRanksChunked implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceLamportRanksChunked(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:574 */
    public static native void comm_trtllm_mnnvl_allreduce_reduceLamportRanksChunked();
}
