package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:166 (function). */
public final class threadblock_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public threadblock_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:166 */
    public static native void attention_cascade_threadblock_sum();
}
