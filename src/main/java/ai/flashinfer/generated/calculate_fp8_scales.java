package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:251 (function). */
public final class calculate_fp8_scales implements ai.flashinfer.NativeMappable {
    private final long address;
    public calculate_fp8_scales(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:251 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_calculate_fp8_scales();
}
