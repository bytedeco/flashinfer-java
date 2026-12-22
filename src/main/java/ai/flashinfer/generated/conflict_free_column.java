package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:54 (function). */
public final class conflict_free_column implements ai.flashinfer.NativeMappable {
    private final long address;
    public conflict_free_column(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:54 */
    public static native void mamba_kernel_selective_state_update_stp_conflict_free_column();
}
