package ai.flashinfer.generated;

/** Generated from topk.cuh:2299 (function). */
public final class FilteredTopKOrderedBits implements ai.flashinfer.NativeMappable {
    private final long address;
    public FilteredTopKOrderedBits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:2299 */
    public static native void topk_FilteredTopKOrderedBits();
}
