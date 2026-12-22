package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:320 (function). */
public final class fusedQKNormRopeKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public fusedQKNormRopeKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:320 */
    public static native void norm_fused_qk_rmsnorm_rope_fusedQKNormRopeKernel();
}
