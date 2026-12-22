package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_simple.cuh:57 (function). */
public final class padDstate implements ai.flashinfer.NativeMappable {
    private final long address;
    public padDstate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:57 */
    public static native void mamba_kernel_selective_state_update_mtp_simple_padDstate();
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:56 */
    public static native void mamba_kernel_selective_state_update_mtp_async_horizontal_padDstate();
}
