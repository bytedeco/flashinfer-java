package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1883 (function). */
public final class add_init_out_swapped implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_init_out_swapped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1883 */
    public static native void mamba_kernel_checkpointing_ssu_common_add_init_out_swapped();
}
