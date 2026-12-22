package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:558 (function). */
public final class launch_topk_cluster_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch_topk_cluster_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fast_topk_clusters_exact.cuh:558 */
    public static native void fast_topk_clusters_exact_launch_topk_cluster_kernel();
}
