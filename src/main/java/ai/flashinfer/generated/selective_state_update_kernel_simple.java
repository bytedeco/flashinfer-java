package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:77 (function). */
public final class selective_state_update_kernel_simple implements ai.flashinfer.NativeMappable {
    private final long address;
    public selective_state_update_kernel_simple(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:77 */
    public static native void mamba_kernel_selective_state_update_stp_selective_state_update_kernel_simple();
}
