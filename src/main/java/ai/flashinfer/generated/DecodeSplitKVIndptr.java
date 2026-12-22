package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:360 (function). */
public final class DecodeSplitKVIndptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public DecodeSplitKVIndptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:360 */
    public static native void attention_scheduler_DecodeSplitKVIndptr();
}
