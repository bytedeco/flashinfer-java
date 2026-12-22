package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1941 (function). */
public final class add_D_skip_swapped implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_D_skip_swapped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1941 */
    public static native void mamba_kernel_checkpointing_ssu_common_add_D_skip_swapped();
}
