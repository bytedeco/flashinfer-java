package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/contracts.cuh:1 (class). */
public final class PVRoleOps implements ai.flashinfer.NativeMappable {
    private final long address;
    public PVRoleOps(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/contracts.cuh. */
    public native long maximum();
    /** Mapped field from attention/mla_swa_sm90/device/contracts.cuh. */
    public native long sum();
}
