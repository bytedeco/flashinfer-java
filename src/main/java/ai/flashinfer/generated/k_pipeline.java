package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:77 (function). */
public final class k_pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:77 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_prefill_fp8_k_pipeline();
}
