package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:13 (function). */
public final class get_lane_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_lane_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:13 */
    public static native void megamoe_detail_ptx_get_lane_idx();
}
