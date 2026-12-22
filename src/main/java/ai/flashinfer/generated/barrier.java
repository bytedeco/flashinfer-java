package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1753 (function). */
public final class barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1753 */
    public static native void comm_trtllm_allreduce_fusion_barrier();
}
