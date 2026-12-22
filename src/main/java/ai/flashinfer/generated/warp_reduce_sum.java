package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:338 (function). */
public final class warp_reduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_reduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:338 */
    public static native void comm_trtllm_allreduce_warp_reduce_sum();
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:209 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_warp_reduce_sum();
    /** attention/sparse_mla_sm120/arch/common.cuh:77 */
    public static native void attention_sparse_mla_sm120_arch_common_warp_reduce_sum();
}
