package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:762 (function). */
public final class prefetch_async_post_gdc implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_async_post_gdc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:762 */
    public static native void mamba_kernel_checkpointing_ssu_main_prefetch_async_post_gdc();
}
