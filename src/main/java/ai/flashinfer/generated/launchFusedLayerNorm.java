package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:855 (function). */
public final class launchFusedLayerNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public launchFusedLayerNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:855 */
    public static native void norm_fused_dit_layernorm_launchFusedLayerNorm();
}
