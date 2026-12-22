package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/precision.cuh:203 (function). */
public final class dequantize implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequantize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:203 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_dequantize();
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:222 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_dequantize_2();
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:242 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_dequantize_3();
}
