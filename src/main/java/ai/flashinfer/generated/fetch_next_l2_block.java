package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:140 (function). */
public final class fetch_next_l2_block implements ai.flashinfer.NativeMappable {
    private final long address;
    public fetch_next_l2_block(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:140 */
    public static native void megamoe_scheduler_fetch_next_l2_block();
}
