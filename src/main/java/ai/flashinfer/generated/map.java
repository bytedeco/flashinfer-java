package ai.flashinfer.generated;

/** Generated from megamoe/sym_buffer.cuh:31 (function). */
public final class map implements ai.flashinfer.NativeMappable {
    private final long address;
    public map(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sym_buffer.cuh:31 */
    public static native void megamoe_sym_buffer_map();
}
