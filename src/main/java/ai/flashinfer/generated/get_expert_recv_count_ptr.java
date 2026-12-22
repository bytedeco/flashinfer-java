package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:211 (function). */
public final class get_expert_recv_count_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_expert_recv_count_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:211 */
    public static native void megamoe_layout_get_expert_recv_count_ptr();
}
