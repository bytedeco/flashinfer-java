package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:129 (function). */
public final class groupQuantSmemSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public groupQuantSmemSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:129 */
    public static native void comm_trtllm_mnnvl_allreduce_groupQuantSmemSize();
}
