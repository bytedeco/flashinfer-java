package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1313 (function). */
public final class compute_dB_scaling implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_dB_scaling(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1313 */
    public static native void mamba_kernel_checkpointing_ssu_common_compute_dB_scaling();
}
