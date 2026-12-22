package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:95 (function). */
public final class role_load implements ai.flashinfer.NativeMappable {
    private final long address;
    public role_load(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:95 */
    public static native void mamba_kernel_selective_state_update_mtp_vertical_role_load();
}
