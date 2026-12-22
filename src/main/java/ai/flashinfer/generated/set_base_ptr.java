package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:291 (function). */
public final class set_base_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_base_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:291 */
    public static native void megamoe_layout_set_base_ptr();
}
