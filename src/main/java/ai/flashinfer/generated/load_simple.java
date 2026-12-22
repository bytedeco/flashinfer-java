package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_simple.cuh:125 (function). */
public final class load_simple implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_simple(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:125 */
    public static native void mamba_kernel_selective_state_update_mtp_simple_load_simple();
}
