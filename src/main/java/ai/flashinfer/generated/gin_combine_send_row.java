package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_channels.cuh:1030 (function). */
public final class gin_combine_send_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_combine_send_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:1030 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_channels_gin_combine_send_row();
}
