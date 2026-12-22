package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:587 (function). */
public final class make_tree_scan_plan implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_tree_scan_plan(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:587 */
    public static native void mamba_kernel_checkpointing_ssu_common_make_tree_scan_plan();
}
