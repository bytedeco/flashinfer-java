package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:376 (function). */
public final class PersistentVariableLengthMergeStatesKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public PersistentVariableLengthMergeStatesKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:376 */
    public static native void attention_cascade_PersistentVariableLengthMergeStatesKernel();
}
