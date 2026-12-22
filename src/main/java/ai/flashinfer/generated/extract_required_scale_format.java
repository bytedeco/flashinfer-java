package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/utils.cuh:265 (function). */
public final class extract_required_scale_format implements ai.flashinfer.NativeMappable {
    private final long address;
    public extract_required_scale_format(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:265 */
    public static native void comm_rdma_moe_alltoall_kernels_utils_extract_required_scale_format();
}
