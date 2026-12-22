package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:299 (function). */
public final class TaskInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public TaskInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:299 */
    public static native void megamoe_scheduler_TaskInfo();
    /** megamoe/scheduler.cuh:302 */
    public static native void megamoe_scheduler_TaskInfo_2();
}
