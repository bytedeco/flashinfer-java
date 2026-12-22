package ai.flashinfer.generated;

/** Generated from attention/hopper/attention_updater.cuh:34 (class). */
public final class Allreduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public Allreduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/attention_updater.cuh. */
    public native long x();
}
