package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:438 (function). */
public final class result implements ai.flashinfer.NativeMappable {
    private final long address;
    public result(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:438 */
    public static native void megamoe_scheduler_result();
}
