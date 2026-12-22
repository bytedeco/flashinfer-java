package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:967 (function). */
public final class add_init_out_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_init_out_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:967 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_add_init_out_8bit();
}
