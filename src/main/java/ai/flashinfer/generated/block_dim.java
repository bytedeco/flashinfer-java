package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:355 (function). */
public final class block_dim implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_dim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:355 */
    public static native void fused_qk_norm_rope_block_dim();
}
