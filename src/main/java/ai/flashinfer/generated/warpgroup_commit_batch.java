package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:265 (function). */
public final class warpgroup_commit_batch implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpgroup_commit_batch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:265 */
    public static native void attention_hopper_warpgroup_commit_batch();
    /** megamoe/detail/ptx.cuh:396 */
    public static native void megamoe_detail_ptx_warpgroup_commit_batch();
    /** colonels/fused_moe_helpers.cuh:94 */
    public static native void colonels_fused_moe_helpers_warpgroup_commit_batch();
}
