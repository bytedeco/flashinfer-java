package ai.flashinfer.generated;

/** Generated from megamoe/sym_buffer.cuh:27 (function). */
public final class get_base_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_base_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sym_buffer.cuh:27 */
    public static native void megamoe_sym_buffer_get_base_ptr();
    /** megamoe/layout.cuh:286 */
    public static native void megamoe_layout_get_base_ptr();
    /** megamoe/layout.cuh:317 */
    public static native void megamoe_layout_get_base_ptr_2();
}
