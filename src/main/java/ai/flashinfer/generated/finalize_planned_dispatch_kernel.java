package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/gin_planned.cuh:56 (function). */
public final class finalize_planned_dispatch_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public finalize_planned_dispatch_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/gin_planned.cuh:56 */
    public static native void comm_rdma_moe_alltoall_gin_planned_finalize_planned_dispatch_kernel();
}
