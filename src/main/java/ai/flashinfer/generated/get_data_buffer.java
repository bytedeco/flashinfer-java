package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:331 (function). */
public final class get_data_buffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_data_buffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:331 */
    public static native void megamoe_layout_get_data_buffer();
}
