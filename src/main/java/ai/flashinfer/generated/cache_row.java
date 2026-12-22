package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:58 (function). */
public final class cache_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public cache_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:58 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_common_cache_row();
}
