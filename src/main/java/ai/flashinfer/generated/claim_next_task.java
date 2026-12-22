package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:471 (function). */
public final class claim_next_task implements ai.flashinfer.NativeMappable {
    private final long address;
    public claim_next_task(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:471 */
    public static native void megamoe_scheduler_claim_next_task();
}
