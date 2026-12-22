package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:222 (function). */
public final class MergeStatesKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStatesKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:222 */
    public static native void attention_cascade_MergeStatesKernel();
}
