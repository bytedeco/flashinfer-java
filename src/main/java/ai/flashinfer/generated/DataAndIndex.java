package ai.flashinfer.generated;

/** Generated from sampling.cuh:658 (class). */
public final class DataAndIndex implements ai.flashinfer.NativeMappable {
    private final long address;
    public DataAndIndex(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long data();
    /** Mapped field from sampling.cuh. */
    public native long index();
}
