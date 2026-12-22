package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:141 (function). */
public final class update_state_async_horizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_state_async_horizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:141 */
    public static native void mamba_kernel_selective_state_update_mtp_async_horizontal_update_state_async_horizontal();
}
