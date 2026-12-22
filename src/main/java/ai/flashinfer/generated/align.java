package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/config.hpp:19 (function). */
public final class align implements ai.flashinfer.NativeMappable {
    private final long address;
    public align(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/config.hpp:19 */
    public static native void comm_rdma_moe_alltoall_config_align();
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:177 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_align();
    /** megamoe/detail/common.cuh:202 */
    public static native void megamoe_detail_common_align();
}
