package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:612 (function). */
public final class tree_path_scan implements ai.flashinfer.NativeMappable {
    private final long address;
    public tree_path_scan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:612 */
    public static native void mamba_kernel_checkpointing_ssu_common_tree_path_scan();
}
