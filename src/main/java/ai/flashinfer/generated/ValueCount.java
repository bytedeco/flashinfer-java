package ai.flashinfer.generated;

/** Generated from sampling.cuh:113 (class). */
public final class ValueCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public ValueCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long value();
    /** Mapped field from sampling.cuh. */
    public native long count();
}
