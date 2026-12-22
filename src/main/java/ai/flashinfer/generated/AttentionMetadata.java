package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:124 (class). */
public final class AttentionMetadata implements ai.flashinfer.NativeMappable {
    private final long address;
    public AttentionMetadata(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long model();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long tokens();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long heads();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long extra_topk();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long extra_page_size();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long extra_page_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long row_stride_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long indices_stride();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long extra_indices_stride();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long lse_stride();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long has_lengths();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long has_extra_lengths();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long has_sink();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long extra_fp4();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long variant();
}
