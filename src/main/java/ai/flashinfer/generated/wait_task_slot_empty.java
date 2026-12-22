package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:498 (function). */
public final class wait_task_slot_empty implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_task_slot_empty(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:498 */
    public static native void megamoe_scheduler_wait_task_slot_empty();
}
