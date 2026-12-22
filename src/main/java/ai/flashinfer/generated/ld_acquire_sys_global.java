package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:55 (function). */
public final class ld_acquire_sys_global implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_acquire_sys_global(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:55 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_ld_acquire_sys_global();
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:61 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_ld_acquire_sys_global_2();
}
