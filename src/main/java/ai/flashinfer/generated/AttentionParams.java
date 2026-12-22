package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_params.cuh:72 (class). */
public final class AttentionParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public AttentionParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long num_heads();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long num_tokens();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long allocated_splits();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long chunks_per_block();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long indices_stride_elems();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_indices_stride_elems();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long out_lse_stride_elems();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_params.cuh. */
    public native long extra_fp4();
}
