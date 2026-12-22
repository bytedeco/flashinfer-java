package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:198 (function). */
public final class broadcast implements ai.flashinfer.NativeMappable {
    private final long address;
    public broadcast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:198 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_broadcast();
}
