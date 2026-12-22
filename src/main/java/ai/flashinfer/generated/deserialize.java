package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:132 (function). */
public final class deserialize implements ai.flashinfer.NativeMappable {
    private final long address;
    public deserialize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:132 */
    public static native void comm_trtllm_allreduce_deserialize();
}
