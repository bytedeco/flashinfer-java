package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:316 (function). */
public final class make_swizzled_layout_rc_transpose implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_swizzled_layout_rc_transpose(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:316 */
    public static native void mamba_kernel_checkpointing_ssu_common_make_swizzled_layout_rc_transpose();
}
