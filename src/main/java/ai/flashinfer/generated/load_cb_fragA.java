package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1474 (function). */
public final class load_cb_fragA implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_cb_fragA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1474 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_cb_fragA();
}
