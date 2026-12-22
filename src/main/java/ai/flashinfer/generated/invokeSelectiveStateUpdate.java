package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:1193 (function). */
public final class invokeSelectiveStateUpdate implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeSelectiveStateUpdate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:1193 */
    public static native void mamba_kernel_selective_state_update_stp_invokeSelectiveStateUpdate();
}
