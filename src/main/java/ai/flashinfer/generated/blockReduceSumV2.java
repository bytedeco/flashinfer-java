package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:399 (function). */
public final class blockReduceSumV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceSumV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:399 */
    public static native void comm_trtllm_moe_allreduce_fusion_blockReduceSumV2();
    /** comm/trtllm_allreduce_fusion.cuh:469 */
    public static native void comm_trtllm_allreduce_fusion_blockReduceSumV2();
    /** trtllm/common/reduceKernelUtils.cuh:197 */
    public static native void trtllm_common_reduceKernelUtils_blockReduceSumV2();
}
