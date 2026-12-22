package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/contracts.cuh:4 (class). */
public final class SoftmaxRowState implements ai.flashinfer.NativeMappable {
    private final long address;
    public SoftmaxRowState(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/contracts.cuh. */
    public native long maximum();
    /** Mapped field from attention/mla_swa_sm90/device/contracts.cuh. */
    public native long sum();
}
