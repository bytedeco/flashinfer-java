package ai.flashinfer.generated;

/** Generated from topk.cuh:3501 (function). */
public final class TopKPageTableTransformDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKPageTableTransformDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3501 */
    public static native void topk_TopKPageTableTransformDispatch();
}
