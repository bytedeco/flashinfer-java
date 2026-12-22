package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:65 (function). */
public final class swizzle implements ai.flashinfer.NativeMappable {
    private final long address;
    public swizzle(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:65 */
    public static native void colonels_fused_moe_helpers_swizzle();
}
