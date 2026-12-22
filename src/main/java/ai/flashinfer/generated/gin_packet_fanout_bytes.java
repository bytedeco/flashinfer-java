package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/gin_channels.cuh:220 (function). */
public final class gin_packet_fanout_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public gin_packet_fanout_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:220 */
    public static native void comm_rdma_moe_alltoall_kernels_gin_channels_gin_packet_fanout_bytes();
}
