package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_params.cuh:44 (class). */
public final class Dsv4Nvfp4AttentionParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public Dsv4Nvfp4AttentionParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long num_tokens();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long page_stride_bytes();
}
