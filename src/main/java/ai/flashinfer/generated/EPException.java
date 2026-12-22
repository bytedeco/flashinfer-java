package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/exception.cuh:16 (class). */
public final class EPException implements ai.flashinfer.NativeMappable {
    private final long address;
    public EPException(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:22 */
    public static native void comm_rdma_moe_alltoall_kernels_exception_EPException();
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:36 */
    public static native void comm_rdma_moe_alltoall_kernels_exception_EPException_2();
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:45 */
    public static native void comm_rdma_moe_alltoall_kernels_exception_EPException_3();
}
