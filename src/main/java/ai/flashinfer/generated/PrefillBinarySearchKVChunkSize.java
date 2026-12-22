package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:100 (function). */
public final class PrefillBinarySearchKVChunkSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillBinarySearchKVChunkSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:100 */
    public static native void attention_scheduler_PrefillBinarySearchKVChunkSize();
}
