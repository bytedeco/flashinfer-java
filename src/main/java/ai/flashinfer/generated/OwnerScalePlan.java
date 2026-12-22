package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/owner_pv.cuh:9 (class). */
public final class OwnerScalePlan implements ai.flashinfer.NativeMappable {
    private final long address;
    public OwnerScalePlan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/owner_pv.cuh. */
    public native long row_scale();
}
