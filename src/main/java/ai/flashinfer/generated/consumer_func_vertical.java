package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:464 (function). */
public final class consumer_func_vertical implements ai.flashinfer.NativeMappable {
    private final long address;
    public consumer_func_vertical(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:464 */
    public static native void mamba_kernel_selective_state_update_stp_consumer_func_vertical();
}
