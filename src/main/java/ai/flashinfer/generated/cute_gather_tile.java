package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_gather.cuh:33 (function). */
public final class cute_gather_tile implements ai.flashinfer.NativeMappable {
    private final long address;
    public cute_gather_tile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_gather.cuh:33 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_nvfp4_gather_cute_gather_tile();
}
