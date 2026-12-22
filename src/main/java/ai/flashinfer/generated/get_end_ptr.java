package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:150 (function). */
public final class get_end_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_end_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:150 */
    public static native void megamoe_layout_get_end_ptr();
    /** megamoe/layout.cuh:322 */
    public static native void megamoe_layout_get_end_ptr_2();
}
