package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1217 (function). */
public final class st_flag_relaxed implements ai.flashinfer.NativeMappable {
    private final long address;
    public st_flag_relaxed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1217 */
    public static native void comm_trtllm_allreduce_fusion_st_flag_relaxed();
}
