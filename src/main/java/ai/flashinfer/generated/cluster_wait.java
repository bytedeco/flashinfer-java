package ai.flashinfer.generated;

/** Generated from mhc/mhc_pre_glm/compact_t256.cuh:115 (function). */
public final class cluster_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mhc/mhc_pre_glm/compact_t256.cuh:115 */
    public static native void mhc_mhc_pre_glm_compact_t256_cluster_wait();
    /** mhc/mhc_pre_glm/frontier_small_split.cuh:122 */
    public static native void mhc_mhc_pre_glm_frontier_small_split_cluster_wait();
    /** mhc/mhc_pre_glm/compact_small_split.cuh:117 */
    public static native void mhc_mhc_pre_glm_compact_small_split_cluster_wait();
}
