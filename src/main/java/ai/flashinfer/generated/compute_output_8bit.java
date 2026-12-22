package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:767 (function). */
public final class compute_output_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_output_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:767 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_compute_output_8bit();
}
