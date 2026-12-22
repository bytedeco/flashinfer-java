package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:177 (function). */
public final class negZero implements ai.flashinfer.NativeMappable {
    private final long address;
    public negZero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:177 */
    public static native void comm_trtllm_mnnvl_allreduce_negZero();
}
