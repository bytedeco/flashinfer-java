package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:32 (function). */
public final class cum_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public cum_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fast_topk_clusters_exact.cuh:32 */
    public static native void fast_topk_clusters_exact_cum_sum();
}
