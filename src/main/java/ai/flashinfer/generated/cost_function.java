package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:992 (function). */
public final class cost_function implements ai.flashinfer.NativeMappable {
    private final long address;
    public cost_function(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:992 */
    public static native void attention_scheduler_cost_function();
}
