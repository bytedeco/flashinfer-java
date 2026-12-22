package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:155 (class). */
public final class ExecutionPlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public ExecutionPlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long numeric();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long implementation();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long cpb();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long chunk_capacity();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long active_splits();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long scratch_split_stride();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long scratch_heads();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long merge();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long head_blocks();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long block_threads();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long shared_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long partial_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long lse_bytes();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long alignment();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long specialized_heads();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long specialized_topk();
}
