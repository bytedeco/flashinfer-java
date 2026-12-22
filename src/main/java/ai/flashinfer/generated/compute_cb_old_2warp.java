package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:242 (function). */
public final class compute_cb_old_2warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_cb_old_2warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:242 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_compute_cb_old_2warp();
}
