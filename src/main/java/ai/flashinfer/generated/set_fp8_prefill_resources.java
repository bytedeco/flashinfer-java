package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:178 (function). */
public final class set_fp8_prefill_resources implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_fp8_prefill_resources(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/attention_plan.h:178 */
    public static native void attention_sparse_mla_sm120_execution_attention_plan_set_fp8_prefill_resources();
}
