package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:244 (function). */
public final class fast_log2_ceil implements ai.flashinfer.NativeMappable {
    private final long address;
    public fast_log2_ceil(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:244 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_fast_log2_ceil();
    /** megamoe/detail/common.cuh:253 */
    public static native void megamoe_detail_common_fast_log2_ceil();
}
