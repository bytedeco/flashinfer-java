package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:132 (function). */
public final class FusedQKNormRopeKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedQKNormRopeKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:132 */
    public static native void fused_qk_norm_rope_FusedQKNormRopeKernel();
}
