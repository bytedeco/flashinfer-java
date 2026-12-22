package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/gin_planned.cuh:30 (function). */
public final class planned_record_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public planned_record_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/gin_planned.cuh:30 */
    public static native void comm_rdma_moe_alltoall_gin_planned_planned_record_row();
}
