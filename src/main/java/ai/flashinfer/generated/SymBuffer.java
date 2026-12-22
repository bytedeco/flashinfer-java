package ai.flashinfer.generated;

/** Generated from megamoe/sym_buffer.cuh:8 (class). */
public final class SymBuffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public SymBuffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/sym_buffer.cuh. */
    public native long base();
    /** Mapped field from megamoe/sym_buffer.cuh. */
    public native long rank_idx();
    /** megamoe/sym_buffer.cuh:18 */
    public static native void megamoe_sym_buffer_SymBuffer();
}
