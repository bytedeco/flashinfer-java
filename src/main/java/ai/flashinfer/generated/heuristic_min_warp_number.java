package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:787 (function). */
public final class heuristic_min_warp_number implements ai.flashinfer.NativeMappable {
    private final long address;
    public heuristic_min_warp_number(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:787 */
    public static native void comm_trtllm_allreduce_heuristic_min_warp_number();
}
