package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:238 (function). */
public final class load_cb_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_cb_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:238 */
    public static native void mamba_kernel_checkpointing_ssu_main_load_cb_async();
}
