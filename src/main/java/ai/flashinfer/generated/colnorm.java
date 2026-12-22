package ai.flashinfer.generated;

/** Generated from mhc/mhc_pre_glm/compact_t256.cuh:161 (function). */
public final class colnorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public colnorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mhc/mhc_pre_glm/compact_t256.cuh:161 */
    public static native void mhc_mhc_pre_glm_compact_t256_colnorm();
    /** mhc/mhc_pre_glm/frontier_small_split.cuh:168 */
    public static native void mhc_mhc_pre_glm_frontier_small_split_colnorm();
    /** mhc/mhc_pre_glm/compact_small_split.cuh:175 */
    public static native void mhc_mhc_pre_glm_compact_small_split_colnorm();
}
