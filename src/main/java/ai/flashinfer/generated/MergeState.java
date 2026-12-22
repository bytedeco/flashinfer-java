package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:582 (function). */
public final class MergeState implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeState(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:582 */
    public static native void attention_cascade_MergeState();
}
