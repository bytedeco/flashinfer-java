package ai.flashinfer.generated;

/** Generated from sampling.cuh:1375 (class). */
public final class SplitRowSamplingTempStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public SplitRowSamplingTempStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long sample();
    /** Mapped field from sampling.cuh. */
    public native long sel_thread();
}
