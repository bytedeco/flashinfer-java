package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:515 (function). */
public final class accumulateOneshotRank implements ai.flashinfer.NativeMappable {
    private final long address;
    public accumulateOneshotRank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:515 */
    public static native void comm_trtllm_mnnvl_allreduce_accumulateOneshotRank();
}
