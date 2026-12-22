package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1172 (function). */
public final class compute_CB_old_2warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_CB_old_2warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1172 */
    public static native void mamba_kernel_checkpointing_ssu_common_compute_CB_old_2warp();
}
