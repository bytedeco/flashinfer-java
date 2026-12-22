package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:65 (function). */
public final class __float2half2_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public __float2half2_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:65 */
    public static native void comm_trtllm_moe_allreduce_fusion___float2half2_rn();
    /** comm/trtllm_allreduce_fusion.cuh:118 */
    public static native void comm_trtllm_allreduce_fusion___float2half2_rn();
    /** trtllm/common/cudaTypeUtils.cuh:280 */
    public static native void trtllm_common_cudaTypeUtils___float2half2_rn();
}
