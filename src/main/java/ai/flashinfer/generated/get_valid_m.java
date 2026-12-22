package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:120 (function). */
public final class get_valid_m implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_valid_m(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:120 */
    public static native void megamoe_scheduler_get_valid_m();
}
