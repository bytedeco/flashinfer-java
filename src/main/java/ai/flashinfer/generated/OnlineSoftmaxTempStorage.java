package ai.flashinfer.generated;

/** Generated from sampling.cuh:168 (class). */
public final class OnlineSoftmaxTempStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public OnlineSoftmaxTempStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from sampling.cuh. */
    public native long max_val();
    /** Mapped field from sampling.cuh. */
    public native long denominator();
}
