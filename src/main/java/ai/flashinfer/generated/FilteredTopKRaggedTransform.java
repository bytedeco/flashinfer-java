package ai.flashinfer.generated;

/** Generated from topk.cuh:3369 (function). */
public final class FilteredTopKRaggedTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public FilteredTopKRaggedTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3369 */
    public static native void topk_FilteredTopKRaggedTransform();
}
