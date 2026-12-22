package ai.flashinfer.generated;

/** Generated from utils.cuh:591 (function). */
public final class swap implements ai.flashinfer.NativeMappable {
    private final long address;
    public swap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** utils.cuh:591 */
    public static native void utils_swap();
    /** megamoe/detail/common.cuh:217 */
    public static native void megamoe_detail_common_swap();
}
