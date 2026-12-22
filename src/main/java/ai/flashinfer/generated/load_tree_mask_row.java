package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:559 (function). */
public final class load_tree_mask_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_tree_mask_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:559 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_tree_mask_row();
}
