package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:294 (class). */
public final class Buffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public Buffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/layout.cuh. */
    public native long data_layout();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_ranks();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_max_tokens_per_rank();
    /** megamoe/layout.cuh:301 */
    public static native void megamoe_layout_Buffer();
}
