package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_device.cuh:79 (function). */
public final class gin_put_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_put_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:79 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_device_gin_put_warp();
}
