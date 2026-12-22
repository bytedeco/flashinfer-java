package ai.flashinfer.generated;

/** Generated from topk.cuh:3576 (function). */
public final class TopKDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3576 */
    public static native void topk_TopKDispatch();
}
