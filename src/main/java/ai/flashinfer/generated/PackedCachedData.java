package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:59 (class). */
public final class PackedCachedData implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackedCachedData(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from fast_topk_clusters_exact.cuh. */
    public native long bits();
    /** Mapped field from fast_topk_clusters_exact.cuh. */
    public native long index();
}
