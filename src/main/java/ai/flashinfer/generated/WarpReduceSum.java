package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:82 (function). */
public final class WarpReduceSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public WarpReduceSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:82 */
    public static native void fused_qk_norm_rope_WarpReduceSum();
}
