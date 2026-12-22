package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:609 (function). */
public final class compute_adjusted_freq_host implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_adjusted_freq_host(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:609 */
    public static native void norm_fused_qk_rmsnorm_rope_compute_adjusted_freq_host();
}
