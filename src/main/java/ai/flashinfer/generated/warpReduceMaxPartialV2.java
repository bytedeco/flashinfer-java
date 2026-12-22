package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:518 (function). */
public final class warpReduceMaxPartialV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceMaxPartialV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:518 */
    public static native void comm_trtllm_allreduce_fusion_warpReduceMaxPartialV2();
}
