package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:30 (function). */
public final class dequantize_dispatch_recv implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequantize_dispatch_recv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:30 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_dequantize_dispatch_recv();
}
