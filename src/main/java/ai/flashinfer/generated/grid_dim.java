package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:354 (function). */
public final class grid_dim implements ai.flashinfer.NativeMappable {
    private final long address;
    public grid_dim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:354 */
    public static native void fused_qk_norm_rope_grid_dim();
}
