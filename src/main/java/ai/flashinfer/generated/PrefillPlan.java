package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:949 (function). */
public final class PrefillPlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillPlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:949 */
    public static native void attention_scheduler_PrefillPlan();
}
