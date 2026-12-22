package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1227 (function). */
public final class next_flag implements ai.flashinfer.NativeMappable {
    private final long address;
    public next_flag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1227 */
    public static native void comm_trtllm_allreduce_fusion_next_flag();
}
