package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:264 (function). */
public final class LamportFlags implements ai.flashinfer.NativeMappable {
    private final long address;
    public LamportFlags(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:264 */
    public static native void comm_trtllm_mnnvl_allreduce_LamportFlags();
}
