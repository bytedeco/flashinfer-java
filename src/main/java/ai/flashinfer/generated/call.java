package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:96 (function). */
public final class call implements ai.flashinfer.NativeMappable {
    private final long address;
    public call(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/attention_plan.h:96 */
    public static native void attention_sparse_mla_sm120_execution_attention_plan_call();
}
