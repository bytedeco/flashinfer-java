package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:781 (function). */
public final class PrefillPlanImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillPlanImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:781 */
    public static native void attention_scheduler_PrefillPlanImpl();
}
