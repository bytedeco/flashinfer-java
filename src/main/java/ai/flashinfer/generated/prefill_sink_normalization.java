package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/cute_prefill/prefill_nvfp4.cuh:60 (function). */
public final class prefill_sink_normalization implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefill_sink_normalization(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_nvfp4.cuh:60 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_prefill_nvfp4_prefill_sink_normalization();
}
