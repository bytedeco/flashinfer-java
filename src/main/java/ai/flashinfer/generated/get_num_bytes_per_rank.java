package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:309 (function). */
public final class get_num_bytes_per_rank implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_bytes_per_rank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:309 */
    public static native void megamoe_layout_get_num_bytes_per_rank();
}
