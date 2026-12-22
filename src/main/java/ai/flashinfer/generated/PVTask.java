package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/contracts.cuh:25 (class). */
public final class PVTask implements ai.flashinfer.NativeMappable {
    private final long address;
    public PVTask(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/contracts.cuh. */
    public native long softmax_scale();
}
