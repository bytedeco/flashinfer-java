package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:474 (function). */
public final class load_state_per_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_state_per_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:474 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_state_per_warp();
}
