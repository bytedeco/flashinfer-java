package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:325 (function). */
public final class get_rank_buffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_rank_buffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:325 */
    public static native void megamoe_layout_get_rank_buffer();
}
