package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:94 (function). */
public final class set_expert_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_expert_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:94 */
    public static native void megamoe_scheduler_set_expert_idx();
}
