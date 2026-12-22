package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:520 (function). */
public final class release_task_info implements ai.flashinfer.NativeMappable {
    private final long address;
    public release_task_info(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:520 */
    public static native void megamoe_scheduler_release_task_info();
}
