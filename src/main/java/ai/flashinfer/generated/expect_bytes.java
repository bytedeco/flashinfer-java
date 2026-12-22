package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1157 (function). */
public final class expect_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public expect_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1157 */
    public static native void colonels_fused_moe_helpers_expect_bytes();
}
