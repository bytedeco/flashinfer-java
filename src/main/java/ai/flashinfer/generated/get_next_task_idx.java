package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:465 (function). */
public final class get_next_task_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_next_task_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:465 */
    public static native void megamoe_scheduler_get_next_task_idx();
}
