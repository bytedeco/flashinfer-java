package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_channels.cuh:195 (function). */
public final class gin_packet_fanout_store implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_packet_fanout_store(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:195 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_channels_gin_packet_fanout_store();
}
