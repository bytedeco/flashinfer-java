package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:273 (function). */
public final class warp_inclusive_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_inclusive_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:273 */
    public static native void megamoe_detail_common_warp_inclusive_sum();
}
