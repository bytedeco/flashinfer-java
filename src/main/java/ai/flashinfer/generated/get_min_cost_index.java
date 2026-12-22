package ai.flashinfer.generated;

/** Generated from attention/blackwell/plan.cuh:33 (function). */
public final class get_min_cost_index implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_min_cost_index(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/plan.cuh:33 */
    public static native void attention_blackwell_plan_get_min_cost_index();
}
