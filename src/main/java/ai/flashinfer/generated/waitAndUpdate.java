package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:327 (function). */
public final class waitAndUpdate implements ai.flashinfer.NativeMappable {
    private final long address;
    public waitAndUpdate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:327 */
    public static native void comm_trtllm_mnnvl_allreduce_waitAndUpdate();
}
