package ai.flashinfer.generated;

/** Generated from fast_topk_clusters_exact.cuh:582 (function). */
public final class get_shared_mem_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_shared_mem_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fast_topk_clusters_exact.cuh:582 */
    public static native void fast_topk_clusters_exact_get_shared_mem_bytes();
}
