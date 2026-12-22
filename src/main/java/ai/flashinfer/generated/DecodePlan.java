package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:521 (function). */
public final class DecodePlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public DecodePlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:521 */
    public static native void attention_scheduler_DecodePlan();
}
