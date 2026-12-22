package ai.flashinfer.generated;

/** Generated from topk.cuh:3386 (function). */
public final class FilteredTopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public FilteredTopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3386 */
    public static native void topk_FilteredTopK();
}
