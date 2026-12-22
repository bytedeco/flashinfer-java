package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:123 (function). */
public final class threadblock_sync_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public threadblock_sync_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:123 */
    public static native void attention_cascade_threadblock_sync_state();
}
