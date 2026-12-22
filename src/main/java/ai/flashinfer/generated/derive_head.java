package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:727 (function). */
public final class derive_head implements ai.flashinfer.NativeMappable {
    private final long address;
    public derive_head(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:727 */
    public static native void mamba_kernel_checkpointing_ssu_main_derive_head();
}
