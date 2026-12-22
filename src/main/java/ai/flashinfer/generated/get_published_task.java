package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:512 (function). */
public final class get_published_task implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_published_task(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:512 */
    public static native void megamoe_scheduler_get_published_task();
}
