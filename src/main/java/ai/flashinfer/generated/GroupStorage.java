package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:68 (class). */
public final class GroupStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public GroupStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_selective_state_update_mtp_vertical.cuh. */
    public native long bar_BC_full();
    /** Mapped field from mamba/kernel_selective_state_update_mtp_vertical.cuh. */
    public native long bar_out_ready();
    /** Mapped field from mamba/kernel_selective_state_update_mtp_vertical.cuh. */
    public native long bar_epilogue_done();
}
