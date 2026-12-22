package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1956 (function). */
public final class compute_z_gating_swapped implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_z_gating_swapped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1956 */
    public static native void mamba_kernel_checkpointing_ssu_common_compute_z_gating_swapped();
}
