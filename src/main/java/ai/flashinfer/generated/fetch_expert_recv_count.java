package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:192 (function). */
public final class fetch_expert_recv_count implements ai.flashinfer.NativeMappable {
    private final long address;
    public fetch_expert_recv_count(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:192 */
    public static native void megamoe_scheduler_fetch_expert_recv_count();
    /** megamoe/scheduler.cuh:394 */
    public static native void megamoe_scheduler_fetch_expert_recv_count_2();
}
