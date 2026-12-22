package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:258 (function). */
public final class warpgroup_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpgroup_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:258 */
    public static native void attention_hopper_warpgroup_arrive();
    /** megamoe/detail/ptx.cuh:395 */
    public static native void megamoe_detail_ptx_warpgroup_arrive();
    /** colonels/fused_moe_helpers.cuh:88 */
    public static native void colonels_fused_moe_helpers_warpgroup_arrive();
}
