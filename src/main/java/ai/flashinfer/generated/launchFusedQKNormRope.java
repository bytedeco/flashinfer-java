package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:652 (function). */
public final class launchFusedQKNormRope implements ai.flashinfer.NativeMappable {
    private final long address;
    public launchFusedQKNormRope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:652 */
    public static native void norm_fused_qk_rmsnorm_rope_launchFusedQKNormRope();
}
