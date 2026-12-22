package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1295 (function). */
public final class TwoStageHolisticPlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public TwoStageHolisticPlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1295 */
    public static native void attention_scheduler_TwoStageHolisticPlan();
}
