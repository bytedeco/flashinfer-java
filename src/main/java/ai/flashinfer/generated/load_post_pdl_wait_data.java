package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:843 (function). */
public final class load_post_pdl_wait_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_post_pdl_wait_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:843 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_post_pdl_wait_data();
}
