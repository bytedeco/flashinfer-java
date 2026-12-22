package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:224 (function). */
public final class get_expert_recv_count_sum_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_expert_recv_count_sum_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:224 */
    public static native void megamoe_layout_get_expert_recv_count_sum_ptr();
    /** megamoe/layout.cuh:231 */
    public static native void megamoe_layout_get_expert_recv_count_sum_ptr_2();
}
