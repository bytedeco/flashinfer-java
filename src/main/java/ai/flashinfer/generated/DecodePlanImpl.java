package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:435 (function). */
public final class DecodePlanImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public DecodePlanImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:435 */
    public static native void attention_scheduler_DecodePlanImpl();
}
