package ai.flashinfer.generated;

/** Generated from topk.cuh:3355 (function). */
public final class FilteredTopKPageTableTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public FilteredTopKPageTableTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3355 */
    public static native void topk_FilteredTopKPageTableTransform();
}
