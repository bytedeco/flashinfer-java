package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:250 (function). */
public final class __float2bfloat162_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public __float2bfloat162_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:250 */
    public static native void comm_trtllm_moe_allreduce_fusion___float2bfloat162_rn();
    /** comm/trtllm_allreduce_fusion.cuh:303 */
    public static native void comm_trtllm_allreduce_fusion___float2bfloat162_rn();
    /** trtllm/common/cudaTypeUtils.cuh:415 */
    public static native void trtllm_common_cudaTypeUtils___float2bfloat162_rn();
}
