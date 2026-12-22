package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:901 (function). */
public final class consumer_func_horizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public consumer_func_horizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:901 */
    public static native void mamba_kernel_selective_state_update_stp_consumer_func_horizontal();
}
