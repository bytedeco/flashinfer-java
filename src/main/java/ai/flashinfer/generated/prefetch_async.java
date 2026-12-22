package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:780 (function). */
public final class prefetch_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:780 */
    public static native void mamba_kernel_checkpointing_ssu_main_prefetch_async();
}
