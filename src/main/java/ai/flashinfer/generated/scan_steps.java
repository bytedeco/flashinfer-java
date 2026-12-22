package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:569 (function). */
public final class scan_steps implements ai.flashinfer.NativeMappable {
    private final long address;
    public scan_steps(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:569 */
    public static native void mamba_kernel_checkpointing_ssu_common_scan_steps();
}
