package ai.flashinfer.generated;

/** Generated from sampling.cuh:181 (class). */
public final class PartialSoftmaxResult implements ai.flashinfer.NativeMappable {
    private final long address;
    public PartialSoftmaxResult(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long max_val();
    /** Mapped field from sampling.cuh. */
    public native long denominator();
}
