package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:47 (function). */
public final class low_precision_combine implements ai.flashinfer.NativeMappable {
    private final long address;
    public low_precision_combine(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:47 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_low_precision_combine();
}
