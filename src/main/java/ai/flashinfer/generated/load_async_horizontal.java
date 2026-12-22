package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:81 (function). */
public final class load_async_horizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_async_horizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:81 */
    public static native void mamba_kernel_selective_state_update_mtp_async_horizontal_load_async_horizontal();
}
