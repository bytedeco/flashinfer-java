package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_stp.cuh:818 (function). */
public final class producer_func_horizontal implements ai.flashinfer.NativeMappable {
    private final long address;
    public producer_func_horizontal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_stp.cuh:818 */
    public static native void mamba_kernel_selective_state_update_stp_producer_func_horizontal();
}
