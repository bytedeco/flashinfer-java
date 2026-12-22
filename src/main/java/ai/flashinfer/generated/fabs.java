package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:294 (function). */
public final class fabs implements ai.flashinfer.NativeMappable {
    private final long address;
    public fabs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:294 */
    public static native void comm_trtllm_moe_allreduce_fusion_fabs();
    /** comm/trtllm_allreduce_fusion.cuh:347 */
    public static native void comm_trtllm_allreduce_fusion_fabs();
    /** trtllm/common/cudaTypeUtils.cuh:452 */
    public static native void trtllm_common_cudaTypeUtils_fabs();
}
