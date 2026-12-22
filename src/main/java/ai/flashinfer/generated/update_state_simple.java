package ai.flashinfer.generated;

/** Generated from mamba/kernel_selective_state_update_mtp_simple.cuh:273 (function). */
public final class update_state_simple implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_state_simple(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:273 */
    public static native void mamba_kernel_selective_state_update_mtp_simple_update_state_simple();
}
