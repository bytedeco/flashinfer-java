package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:246 (function). */
public final class for_each_linear2_block implements ai.flashinfer.NativeMappable {
    private final long address;
    public for_each_linear2_block(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:246 */
    public static native void megamoe_scheduler_for_each_linear2_block();
}
