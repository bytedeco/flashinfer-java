package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:30 (function). */
public final class nvfp4_smem_tile implements ai.flashinfer.NativeMappable {
    private final long address;
    public nvfp4_smem_tile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:30 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_nvfp4_mma_nvfp4_smem_tile();
}
