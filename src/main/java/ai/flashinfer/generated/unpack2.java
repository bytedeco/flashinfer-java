package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:191 (function). */
public final class unpack2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public unpack2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:191 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_unpack2();
}
