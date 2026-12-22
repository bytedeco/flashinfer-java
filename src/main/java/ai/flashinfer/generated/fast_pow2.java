package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:238 (function). */
public final class fast_pow2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fast_pow2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:238 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_fast_pow2();
    /** megamoe/detail/common.cuh:248 */
    public static native void megamoe_detail_common_fast_pow2();
}
