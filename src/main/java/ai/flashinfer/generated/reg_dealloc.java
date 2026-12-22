package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1248 (function). */
public final class reg_dealloc implements ai.flashinfer.NativeMappable {
    private final long address;
    public reg_dealloc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1248 */
    public static native void colonels_fused_moe_helpers_reg_dealloc();
}
