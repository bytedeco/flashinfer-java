package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:208 (function). */
public final class for_each_block implements ai.flashinfer.NativeMappable {
    private final long address;
    public for_each_block(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:208 */
    public static native void megamoe_scheduler_for_each_block();
}
