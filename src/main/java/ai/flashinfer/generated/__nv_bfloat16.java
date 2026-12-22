package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:347 (function). */
public final class __nv_bfloat16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public __nv_bfloat16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:347 */
    public static native void comm_trtllm_moe_allreduce_fusion___nv_bfloat16();
    /** comm/trtllm_allreduce_fusion.cuh:400 */
    public static native void comm_trtllm_allreduce_fusion___nv_bfloat16();
    /** trtllm/common/cudaTypeUtils.cuh:520 */
    public static native void trtllm_common_cudaTypeUtils___nv_bfloat16();
}
