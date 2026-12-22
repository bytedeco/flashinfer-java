package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/gin_planned.cuh:10 (function). */
public final class planned_pack_header implements ai.flashinfer.NativeMappable {
    private final long address;
    public planned_pack_header(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/gin_planned.cuh:10 */
    public static native void comm_rdma_moe_alltoall_gin_planned_planned_pack_header();
}
