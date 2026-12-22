package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/gin_layout.cuh:26 (function). */
public final class aligned implements ai.flashinfer.NativeMappable {
    private final long address;
    public aligned(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/gin_layout.cuh:26 */
    public static native void comm_rdma_moe_alltoall_gin_layout_aligned();
}
