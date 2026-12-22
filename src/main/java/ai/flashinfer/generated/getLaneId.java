package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:14 (function). */
public final class getLaneId implements ai.flashinfer.NativeMappable {
    private final long address;
    public getLaneId(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fast_topk_clusters_exact.cuh:14 */
    public static native void fast_topk_clusters_exact_getLaneId();
}
