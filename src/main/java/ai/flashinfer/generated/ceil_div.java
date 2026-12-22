package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/config.hpp:14 (function). */
public final class ceil_div implements ai.flashinfer.NativeMappable {
    private final long address;
    public ceil_div(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/config.hpp:14 */
    public static native void comm_rdma_moe_alltoall_config_ceil_div();
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:172 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_ceil_div();
    /** comm/mixed_comm_decl.cuh:148 */
    public static native void comm_mixed_comm_decl_ceil_div();
    /** comm/mixed_comm_decl.cuh:153 */
    public static native void comm_mixed_comm_decl_ceil_div_2();
    /** attention/scheduler.cuh:1355 */
    public static native void attention_scheduler_ceil_div();
    /** attention/scheduler.cuh:1701 */
    public static native void attention_scheduler_ceil_div_2();
    /** attention/blackwell/collective/fmha_fusion.hpp:44 */
    public static native void attention_blackwell_collective_fmha_fusion_ceil_div();
    /** utils.cuh:343 */
    public static native void utils_ceil_div();
    /** utils.cuh:351 */
    public static native void utils_ceil_div_2();
    /** megamoe/detail/common.cuh:193 */
    public static native void megamoe_detail_common_ceil_div();
}
