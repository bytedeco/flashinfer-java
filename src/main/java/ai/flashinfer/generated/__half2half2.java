package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:70 (function). */
public final class __half2half2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public __half2half2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:70 */
    public static native void comm_trtllm_moe_allreduce_fusion___half2half2();
    /** comm/trtllm_allreduce_fusion.cuh:123 */
    public static native void comm_trtllm_allreduce_fusion___half2half2();
    /** trtllm/common/cudaTypeUtils.cuh:285 */
    public static native void trtllm_common_cudaTypeUtils___half2half2();
}
