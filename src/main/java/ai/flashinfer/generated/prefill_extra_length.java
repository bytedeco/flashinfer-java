package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:52 (function). */
public final class prefill_extra_length implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefill_extra_length(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:52 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_common_prefill_extra_length();
}
