package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:881 (function). */
public final class wgmma128_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma128_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:881 */
    public static native void colonels_fused_moe_helpers_wgmma128_bf16();
}
