package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:647 (function). */
public final class MergeStates implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStates(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:647 */
    public static native void attention_cascade_MergeStates();
}
