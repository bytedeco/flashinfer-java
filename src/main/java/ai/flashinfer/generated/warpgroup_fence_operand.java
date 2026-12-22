package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:400 (function). */
public final class warpgroup_fence_operand implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpgroup_fence_operand(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:400 */
    public static native void megamoe_detail_ptx_warpgroup_fence_operand();
    /** megamoe/detail/ptx.cuh:402 */
    public static native void megamoe_detail_ptx_warpgroup_fence_operand_2();
    /** megamoe/detail/mma_sm90.cuh:117 */
    public static native void megamoe_detail_mma_sm90_warpgroup_fence_operand();
}
