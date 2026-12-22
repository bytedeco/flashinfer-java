package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:133 (function). */
public final class make_half2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_half2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:133 */
    public static native void comm_trtllm_moe_allreduce_fusion_make_half2();
    /** comm/trtllm_allreduce_fusion.cuh:186 */
    public static native void comm_trtllm_allreduce_fusion_make_half2();
    /** trtllm/common/cudaTypeUtils.cuh:348 */
    public static native void trtllm_common_cudaTypeUtils_make_half2();
}
