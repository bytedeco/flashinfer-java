package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:51 (function). */
public final class st_release_sys_global implements ai.flashinfer.NativeMappable {
    private final long address;
    public st_release_sys_global(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:51 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_st_release_sys_global();
}
