package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1276 (class). */
public final class Entry implements ai.flashinfer.NativeMappable {
    private final long address;
    public Entry(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from pos_enc.cuh. */
    public native long device();
    /** Mapped field from pos_enc.cuh. */
    public native long num_threads();
    /** Mapped field from pos_enc.cuh. */
    public native long num_ctas();
}
