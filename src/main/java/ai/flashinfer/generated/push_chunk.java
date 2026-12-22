package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:420 (function). */
public final class push_chunk implements ai.flashinfer.NativeMappable {
    private final long address;
    public push_chunk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:420 */
    public static native void comm_allreduce_fusion_ws2_specialized_push_chunk();
}
