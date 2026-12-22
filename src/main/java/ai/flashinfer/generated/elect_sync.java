package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1316 (function). */
public final class elect_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public elect_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1316 */
    public static native void colonels_fused_moe_helpers_elect_sync();
}
