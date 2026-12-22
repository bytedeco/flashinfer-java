package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:1351 (function). */
public final class checkpointing_ssu_kernel_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public checkpointing_ssu_kernel_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1351 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_checkpointing_ssu_kernel_8bit();
}
