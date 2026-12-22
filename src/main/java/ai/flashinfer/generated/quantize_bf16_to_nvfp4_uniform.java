package ai.flashinfer.generated;

/** Generated from comm/rdma_moe_alltoall/kernels/extension_api.cuh:20 (function). */
public final class quantize_bf16_to_nvfp4_uniform implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_bf16_to_nvfp4_uniform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:20 */
    public static native void comm_rdma_moe_alltoall_kernels_extension_api_quantize_bf16_to_nvfp4_uniform();
}
