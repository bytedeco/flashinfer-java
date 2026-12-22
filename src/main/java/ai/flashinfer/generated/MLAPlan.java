package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1633 (function). */
public final class MLAPlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public MLAPlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1633 */
    public static native void attention_scheduler_MLAPlan();
}
