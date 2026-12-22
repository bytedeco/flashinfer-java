package ai.flashinfer.generated;

/** Generated from mamba/invoke_selective_state_update_mtp.cuh:30 (function). */
public final class dispatchCtasPerHead implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchCtasPerHead(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/invoke_selective_state_update_mtp.cuh:30 */
    public static native void mamba_invoke_selective_state_update_mtp_dispatchCtasPerHead();
}
