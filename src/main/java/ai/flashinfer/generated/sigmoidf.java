package ai.flashinfer.generated;

/** Generated from mhc/mhc_pre_glm/compact_t256.cuh:150 (function). */
public final class sigmoidf implements ai.flashinfer.NativeMappable {
    private final long address;
    public sigmoidf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mhc/mhc_pre_glm/compact_t256.cuh:150 */
    public static native void mhc_mhc_pre_glm_compact_t256_sigmoidf();
    /** mhc/mhc_pre_glm/frontier_small_split.cuh:157 */
    public static native void mhc_mhc_pre_glm_frontier_small_split_sigmoidf();
    /** mhc/mhc_pre_glm/compact_small_split.cuh:164 */
    public static native void mhc_mhc_pre_glm_compact_small_split_sigmoidf();
}
