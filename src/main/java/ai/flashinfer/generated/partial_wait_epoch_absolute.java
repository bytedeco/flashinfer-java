package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/gin_local_partial.cuh:47 (function). */
public final class partial_wait_epoch_absolute implements ai.flashinfer.NativeMappable {
    private final long address;
    public partial_wait_epoch_absolute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/gin_local_partial.cuh:47 */
    public static native void comm_rdma_moe_alltoall_gin_local_partial_partial_wait_epoch_absolute();
}
