package ai.flashinfer.generated;

/** Generated from topk.cuh:3542 (function). */
public final class TopKRaggedTransformDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKRaggedTransformDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3542 */
    public static native void topk_TopKRaggedTransformDispatch();
}
