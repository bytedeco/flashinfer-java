package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:217 (function). */
public final class get_recv_count_sum_set_stride implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_recv_count_sum_set_stride(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:217 */
    public static native void megamoe_layout_get_recv_count_sum_set_stride();
}
