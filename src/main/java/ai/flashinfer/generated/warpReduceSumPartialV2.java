package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:452 (function). */
public final class warpReduceSumPartialV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceSumPartialV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:452 */
    public static native void comm_trtllm_allreduce_fusion_warpReduceSumPartialV2();
}
