package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1723 (function). */
public final class lamportInitializeAll implements ai.flashinfer.NativeMappable {
    private final long address;
    public lamportInitializeAll(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1723 */
    public static native void comm_trtllm_allreduce_lamportInitializeAll();
}
