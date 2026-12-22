package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:28 (function). */
public final class dequantize_fp8_to_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequantize_fp8_to_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:28 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_dequantize_fp8_to_bf16();
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:168 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_dequantize_fp8_to_bf16();
}
