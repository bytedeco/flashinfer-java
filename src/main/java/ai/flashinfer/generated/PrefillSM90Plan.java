package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1062 (function). */
public final class PrefillSM90Plan implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillSM90Plan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1062 */
    public static native void attention_scheduler_PrefillSM90Plan();
}
