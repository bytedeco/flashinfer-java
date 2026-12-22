package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:506 (function). */
public final class warpReduceMaxV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceMaxV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:506 */
    public static native void comm_trtllm_allreduce_fusion_warpReduceMaxV2();
    /** trtllm/common/reduceKernelUtils.cuh:223 */
    public static native void trtllm_common_reduceKernelUtils_warpReduceMaxV2();
}
