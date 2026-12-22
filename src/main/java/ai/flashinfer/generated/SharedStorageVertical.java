package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:84 (class). */
public final class SharedStorageVertical implements ai.flashinfer.NativeMappable {
    private final long address;
    public SharedStorageVertical(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_selective_state_update_mtp_vertical.cuh. */
    public native long bar_consumers();
}
