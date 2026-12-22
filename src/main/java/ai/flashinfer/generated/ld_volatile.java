package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:145 (function). */
public final class ld_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:145 */
    public static native void comm_allreduce_fusion_ws2_specialized_ld_volatile();
    /** megamoe/detail/ptx.cuh:227 */
    public static native void megamoe_detail_ptx_ld_volatile();
    /** megamoe/detail/ptx.cuh:232 */
    public static native void megamoe_detail_ptx_ld_volatile_2();
    /** megamoe/detail/ptx.cuh:315 */
    public static native void megamoe_detail_ptx_ld_volatile_3();
}
