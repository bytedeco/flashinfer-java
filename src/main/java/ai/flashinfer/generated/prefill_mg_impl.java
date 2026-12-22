package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_mg.cuh:47 (function). */
public final class prefill_mg_impl implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefill_mg_impl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_mg.cuh:47 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_mg_prefill_mg_impl();
}
