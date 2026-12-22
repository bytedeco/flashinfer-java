package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:228 (function). */
public final class get_lane_id implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_lane_id(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:228 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_get_lane_id();
    /** utils.cuh:530 */
    public static native void utils_get_lane_id();
}
