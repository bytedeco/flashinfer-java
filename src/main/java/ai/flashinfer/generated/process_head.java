package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:905 (function). */
public final class process_head implements ai.flashinfer.NativeMappable {
    private final long address;
    public process_head(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:905 */
    public static native void mamba_kernel_checkpointing_ssu_main_process_head();
}
