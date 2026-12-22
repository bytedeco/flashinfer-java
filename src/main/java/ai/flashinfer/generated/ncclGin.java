package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_device.cuh:74 (function). */
public final class ncclGin implements ai.flashinfer.NativeMappable {
    private final long address;
    public ncclGin(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:74 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_device_ncclGin();
}
