package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:39 (function). */
public final class dispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:39 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_dispatch();
    /** top_p_renorm_specialized.cuh:776 */
    public static native void top_p_renorm_specialized_dispatch();
}
