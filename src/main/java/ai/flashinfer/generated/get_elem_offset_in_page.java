package ai.flashinfer.generated;

/** Generated from page.cuh:217 (function). */
public final class get_elem_offset_in_page implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_elem_offset_in_page(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** page.cuh:217 */
    public static native void page_get_elem_offset_in_page();
}
