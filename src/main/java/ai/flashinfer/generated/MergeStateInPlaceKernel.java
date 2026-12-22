package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:89 (function). */
public final class MergeStateInPlaceKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStateInPlaceKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:89 */
    public static native void attention_cascade_MergeStateInPlaceKernel();
}
