package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_params.cuh:14 (class). */
public final class PrefillColdParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillColdParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long num_tokens();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long kv_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long out_lse_stride_elems();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_topk();
}
