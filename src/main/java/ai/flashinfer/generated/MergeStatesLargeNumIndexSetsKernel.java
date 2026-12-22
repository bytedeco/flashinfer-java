package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:285 (function). */
public final class MergeStatesLargeNumIndexSetsKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStatesLargeNumIndexSetsKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:285 */
    public static native void attention_cascade_MergeStatesLargeNumIndexSetsKernel();
}
