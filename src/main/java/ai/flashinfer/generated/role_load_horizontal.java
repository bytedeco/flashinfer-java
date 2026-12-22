package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_horizontal.cuh:88 (function). */
public final class role_load_horizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public role_load_horizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_horizontal.cuh:88 */
    public static native void mamba_kernel_selective_state_update_mtp_horizontal_role_load_horizontal();
}
