package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:73 (function). */
public final class atomic_add_release_global implements ai.flashinfer.NativeMappable {
    private final long address;
    public atomic_add_release_global(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:73 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_atomic_add_release_global();
}
