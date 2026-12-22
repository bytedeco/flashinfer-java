package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1108 (function). */
public final class cta_cost_heap implements ai.flashinfer.NativeMappable {
    private final long address;
    public cta_cost_heap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1108 */
    public static native void attention_scheduler_cta_cost_heap();
}
