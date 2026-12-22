package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:234 (function). */
public final class fast_rcp implements ai.flashinfer.NativeMappable {
    private final long address;
    public fast_rcp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:234 */
    public static native void megamoe_detail_common_fast_rcp();
}
