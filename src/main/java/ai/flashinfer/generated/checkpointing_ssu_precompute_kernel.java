package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:348 (function). */
public final class checkpointing_ssu_precompute_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public checkpointing_ssu_precompute_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:348 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_checkpointing_ssu_precompute_kernel();
}
