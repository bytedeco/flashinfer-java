package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:97 (function). */
public final class __float2half implements ai.flashinfer.NativeMappable {
    private final long address;
    public __float2half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:97 */
    public static native void comm_vllm_custom_all_reduce___float2half();
    /** comm/pcie_ipc_all_reduce.cuh:290 */
    public static native void comm_pcie_ipc_all_reduce___float2half();
    /** comm/trtllm_moe_allreduce_fusion.cuh:185 */
    public static native void comm_trtllm_moe_allreduce_fusion___float2half();
    /** comm/trtllm_mnnvl_allreduce.cuh:175 */
    public static native void comm_trtllm_mnnvl_allreduce___float2half();
    /** comm/trtllm_allreduce_fusion.cuh:238 */
    public static native void comm_trtllm_allreduce_fusion___float2half();
    /** trtllm/common/cudaTypeUtils.cuh:390 */
    public static native void trtllm_common_cudaTypeUtils___float2half();
}
