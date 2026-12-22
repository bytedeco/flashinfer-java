package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:260 (function). */
public final class warpgroup_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpgroup_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:260 */
    public static native void attention_hopper_warpgroup_wait();
    /** megamoe/detail/ptx.cuh:406 */
    public static native void megamoe_detail_ptx_warpgroup_wait();
    /** colonels/fused_moe_helpers.cuh:100 */
    public static native void colonels_fused_moe_helpers_warpgroup_wait();
}
