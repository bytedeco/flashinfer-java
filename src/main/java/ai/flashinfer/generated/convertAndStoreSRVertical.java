package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:145 (function). */
public final class convertAndStoreSRVertical implements ai.flashinfer.NativeMappable {
    private final long address;
    public convertAndStoreSRVertical(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:145 */
    public static native void mamba_kernel_selective_state_update_mtp_vertical_convertAndStoreSRVertical();
}
