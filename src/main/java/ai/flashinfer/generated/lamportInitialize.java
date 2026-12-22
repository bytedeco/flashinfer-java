package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1712 (function). */
public final class lamportInitialize implements ai.flashinfer.NativeMappable {
    private final long address;
    public lamportInitialize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1712 */
    public static native void comm_trtllm_allreduce_lamportInitialize();
}
