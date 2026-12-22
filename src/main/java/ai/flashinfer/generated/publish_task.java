package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:502 (function). */
public final class publish_task implements ai.flashinfer.NativeMappable {
    private final long address;
    public publish_task(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:502 */
    public static native void megamoe_scheduler_publish_task();
}
