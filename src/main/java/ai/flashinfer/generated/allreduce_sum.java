package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1589 (function). */
public final class allreduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1589 */
    public static native void comm_trtllm_allreduce_fusion_allreduce_sum();
}
