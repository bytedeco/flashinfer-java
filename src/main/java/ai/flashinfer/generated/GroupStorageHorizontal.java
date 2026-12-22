package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_horizontal.cuh:62 (class). */
public final class GroupStorageHorizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public GroupStorageHorizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_selective_state_update_mtp_horizontal.cuh. */
    public native long bar_out_ready();
}
