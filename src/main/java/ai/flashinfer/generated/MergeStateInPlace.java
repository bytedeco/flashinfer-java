package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:614 (function). */
public final class MergeStateInPlace implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStateInPlace(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:614 */
    public static native void attention_cascade_MergeStateInPlace();
}
