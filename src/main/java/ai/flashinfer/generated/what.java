package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/exception.cuh:27 (function). */
public final class what implements ai.flashinfer.NativeMappable {
    private final long address;
    public what(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:27 */
    public static native void comm_rdma_moe_alltoall_kernels_exception_what();
    /** exception.h:85 */
    public static native void exception_what();
}
