package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:364 (function). */
public final class advance_schedule_pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_schedule_pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:364 */
    public static native void megamoe_scheduler_advance_schedule_pipeline();
}
