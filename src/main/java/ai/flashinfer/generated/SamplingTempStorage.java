package ai.flashinfer.generated;

/** Generated from sampling.cuh:145 (class). */
public final class SamplingTempStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public SamplingTempStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long sampled_id();
    /** Mapped field from sampling.cuh. */
    public native long last_valid_id();
    /** Mapped field from sampling.cuh. */
    public native long max_val();
    /** Mapped field from sampling.cuh. */
    public native long value();
    /** Mapped field from sampling.cuh. */
    public native long pair();
}
