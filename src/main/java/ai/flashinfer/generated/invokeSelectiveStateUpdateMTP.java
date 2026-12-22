package ai.flashinfer.generated;

/** Generated from mamba/invoke_selective_state_update_mtp.cuh:47 (function). */
public final class invokeSelectiveStateUpdateMTP implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeSelectiveStateUpdateMTP(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/invoke_selective_state_update_mtp.cuh:47 */
    public static native void mamba_invoke_selective_state_update_mtp_invokeSelectiveStateUpdateMTP();
}
