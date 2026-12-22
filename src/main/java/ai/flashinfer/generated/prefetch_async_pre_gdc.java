package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:747 (function). */
public final class prefetch_async_pre_gdc implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_async_pre_gdc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:747 */
    public static native void mamba_kernel_checkpointing_ssu_main_prefetch_async_pre_gdc();
}
