package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:496 (function). */
public final class task_info_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public task_info_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:496 */
    public static native void megamoe_scheduler_task_info_t();
}
