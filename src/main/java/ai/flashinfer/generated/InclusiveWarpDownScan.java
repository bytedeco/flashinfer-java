package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:20 (function). */
public final class InclusiveWarpDownScan implements ai.flashinfer.NativeMappable {
    private final long address;
    public InclusiveWarpDownScan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fast_topk_clusters_exact.cuh:20 */
    public static native void fast_topk_clusters_exact_InclusiveWarpDownScan();
}
