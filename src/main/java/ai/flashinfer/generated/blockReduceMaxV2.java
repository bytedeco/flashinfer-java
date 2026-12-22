package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:535 (function). */
public final class blockReduceMaxV2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceMaxV2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:535 */
    public static native void comm_trtllm_allreduce_fusion_blockReduceMaxV2();
    /** trtllm/common/reduceKernelUtils.cuh:234 */
    public static native void trtllm_common_reduceKernelUtils_blockReduceMaxV2();
}
