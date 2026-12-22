package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1011 (function). */
public final class max implements ai.flashinfer.NativeMappable {
    private final long address;
    public max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1011 */
    public static native void attention_scheduler_max();
}
