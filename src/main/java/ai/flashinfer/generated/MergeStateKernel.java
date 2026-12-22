package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:44 (function). */
public final class MergeStateKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public MergeStateKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:44 */
    public static native void attention_cascade_MergeStateKernel();
}
