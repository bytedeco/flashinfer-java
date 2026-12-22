package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:187 (function). */
public final class load_x implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_x(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:187 */
    public static native void mamba_kernel_checkpointing_ssu_main_load_x();
}
