package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/precision.cuh:50 (function). */
public final class e2m1_to_fp32_vec implements ai.flashinfer.NativeMappable {
    private final long address;
    public e2m1_to_fp32_vec(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:50 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_e2m1_to_fp32_vec();
}
