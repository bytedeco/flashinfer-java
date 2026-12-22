package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1109 (function). */
public final class init_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1109 */
    public static native void colonels_fused_moe_helpers_init_barrier();
}
