package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:695 (function). */
public final class VariableLengthMergeStates implements ai.flashinfer.NativeMappable {
    private final long address;
    public VariableLengthMergeStates(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:695 */
    public static native void attention_cascade_VariableLengthMergeStates();
}
