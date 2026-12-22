package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:305 (function). */
public final class warp_reduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_reduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:305 */
    public static native void megamoe_detail_common_warp_reduce();
}
