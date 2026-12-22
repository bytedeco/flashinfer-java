package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:804 (class). */
public final class SharedStorageHorizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public SharedStorageHorizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_selective_state_update_stp.cuh. */
    public native long bar_consumers();
}
