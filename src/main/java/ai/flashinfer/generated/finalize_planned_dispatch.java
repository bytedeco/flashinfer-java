package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:36 (function). */
public final class finalize_planned_dispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public finalize_planned_dispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:36 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_finalize_planned_dispatch();
    /** comm/rdma_moe_alltoall/gin_planned.cuh:99 */
    public static native void comm_rdma_moe_alltoall_gin_planned_finalize_planned_dispatch();
}
