package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:1297 (function). */
public final class checkpointing_ssu_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public checkpointing_ssu_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:1297 */
    public static native void mamba_kernel_checkpointing_ssu_checkpointing_ssu_kernel();
}
