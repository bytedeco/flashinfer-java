package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:388 (function). */
public final class warpReduceSumV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceSumV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:388 */
    public static native void comm_trtllm_moe_allreduce_fusion_warpReduceSumV2();
    /** comm/trtllm_allreduce_fusion.cuh:441 */
    public static native void comm_trtllm_allreduce_fusion_warpReduceSumV2();
    /** trtllm/common/reduceKernelUtils.cuh:186 */
    public static native void trtllm_common_reduceKernelUtils_warpReduceSumV2();
}
