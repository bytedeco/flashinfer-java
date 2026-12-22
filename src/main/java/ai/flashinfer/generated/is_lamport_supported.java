package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:79 (function). */
public final class is_lamport_supported implements ai.flashinfer.NativeMappable {
    private final long address;
    public is_lamport_supported(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:79 */
    public static native void comm_trtllm_allreduce_is_lamport_supported();
}
