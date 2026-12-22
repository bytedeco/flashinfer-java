package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:453 (function). */
public final class wgmma128 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma128(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:453 */
    public static native void colonels_fused_moe_helpers_wgmma128();
}
