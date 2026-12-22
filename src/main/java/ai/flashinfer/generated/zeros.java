package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:165 (function). */
public final class zeros implements ai.flashinfer.NativeMappable {
    private final long address;
    public zeros(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:165 */
    public static native void megamoe_detail_common_zeros();
}
