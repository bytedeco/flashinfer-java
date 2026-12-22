package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:708 (function). */
public final class wgmma80_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma80_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:708 */
    public static native void colonels_fused_moe_helpers_wgmma80_bf16();
}
