package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:909 (function). */
public final class load_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:909 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_data();
}
