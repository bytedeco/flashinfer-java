package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:182 (function). */
public final class pack2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public pack2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:182 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_pack2();
    /** comm/allreduce_fusion_ws2_specialized.cuh:240 */
    public static native void comm_allreduce_fusion_ws2_specialized_pack2();
    /** attention/qsa_sparse_paged.cuh:173 */
    public static native void attention_qsa_sparse_paged_pack2();
}
