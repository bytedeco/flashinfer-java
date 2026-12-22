package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/launch.cuh:38 (function). */
public final class cuda_exception implements ai.flashinfer.NativeMappable {
    private final long address;
    public cuda_exception(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/launch.cuh:38 */
    public static native void comm_rdma_moe_alltoall_kernels_launch_cuda_exception();
}
