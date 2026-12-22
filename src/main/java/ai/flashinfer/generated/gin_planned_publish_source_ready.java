package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_channels.cuh:127 (function). */
public final class gin_planned_publish_source_ready implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_planned_publish_source_ready(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:127 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_channels_gin_planned_publish_source_ready();
}
