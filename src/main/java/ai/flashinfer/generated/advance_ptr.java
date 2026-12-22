package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:187 (function). */
public final class advance_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:187 */
    public static native void megamoe_detail_common_advance_ptr();
}
