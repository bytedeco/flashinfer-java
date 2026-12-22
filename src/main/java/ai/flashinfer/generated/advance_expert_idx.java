package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:88 (function). */
public final class advance_expert_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_expert_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:88 */
    public static native void megamoe_scheduler_advance_expert_idx();
}
