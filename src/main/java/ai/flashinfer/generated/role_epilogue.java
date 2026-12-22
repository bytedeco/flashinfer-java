package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_vertical.cuh:327 (function). */
public final class role_epilogue implements ai.flashinfer.NativeMappable {
    private final long address;
    public role_epilogue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:327 */
    public static native void mamba_kernel_selective_state_update_mtp_vertical_role_epilogue();
}
