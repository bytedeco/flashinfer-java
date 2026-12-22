package ai.flashinfer.generated;

/** Generated from fused_qk_norm_rope.cuh:93 (function). */
public final class ComputeFreqYarn implements ai.flashinfer.NativeMappable {
    private final long address;
    public ComputeFreqYarn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_qk_norm_rope.cuh:93 */
    public static native void fused_qk_norm_rope_ComputeFreqYarn();
}
