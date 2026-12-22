package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:431 (function). */
public final class create_task implements ai.flashinfer.NativeMappable {
    private final long address;
    public create_task(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:431 */
    public static native void megamoe_scheduler_create_task();
    /** megamoe/scheduler.cuh:481 */
    public static native void megamoe_scheduler_create_task_2();
}
