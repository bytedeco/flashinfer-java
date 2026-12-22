package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_device.cuh:16 (function). */
public final class gin_source_ready_ctas implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_source_ready_ctas(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:16 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_device_gin_source_ready_ctas();
}
