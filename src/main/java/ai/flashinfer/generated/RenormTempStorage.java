package ai.flashinfer.generated;

/** Generated from sampling.cuh:2097 (class). */
public final class RenormTempStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public RenormTempStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long max_val();
    /** Mapped field from sampling.cuh. */
    public native long min_val();
    /** Mapped field from sampling.cuh. */
    public native long row_sum();
}
