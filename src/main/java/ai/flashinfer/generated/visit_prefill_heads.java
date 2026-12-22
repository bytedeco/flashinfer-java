package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:25 (function). */
public final class visit_prefill_heads implements ai.flashinfer.NativeMappable {
    private final long address;
    public visit_prefill_heads(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/attention_plan.h:25 */
    public static native void attention_sparse_mla_sm120_execution_attention_plan_visit_prefill_heads();
}
