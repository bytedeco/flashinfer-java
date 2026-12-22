package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:184 (function). */
public final class role_update_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public role_update_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:184 */
    public static native void mamba_kernel_selective_state_update_mtp_vertical_role_update_state();
}
