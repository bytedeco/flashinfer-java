package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:64 (class). */
public final class TopkResults implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopkResults(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from fast_topk_clusters_exact.cuh. */
    public native long local_topk_num();
    /** Mapped field from fast_topk_clusters_exact.cuh. */
    public native long local_topk_start();
}
