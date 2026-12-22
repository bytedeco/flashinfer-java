package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:555 (function). */
public final class PrefillSplitQOKVIndptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillSplitQOKVIndptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:555 */
    public static native void attention_scheduler_PrefillSplitQOKVIndptr();
}
