package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_simple.cuh:100 (function). */
public final class cp_async_state_cooperative implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp_async_state_cooperative(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:100 */
    public static native void mamba_kernel_selective_state_update_mtp_simple_cp_async_state_cooperative();
}
