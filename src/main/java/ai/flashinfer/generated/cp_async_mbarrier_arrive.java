package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1116 (function). */
public final class cp_async_mbarrier_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_mbarrier_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1116 */
    public static native void colonels_fused_moe_helpers_cp_async_mbarrier_arrive();
}
