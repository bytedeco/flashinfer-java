package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:520 (function). */
public final class wgmma8_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma8_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:520 */
    public static native void colonels_fused_moe_helpers_wgmma8_bf16();
}
