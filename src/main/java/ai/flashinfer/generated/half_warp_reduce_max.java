package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:218 (function). */
public final class half_warp_reduce_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public half_warp_reduce_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:218 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_half_warp_reduce_max();
}
