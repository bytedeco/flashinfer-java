package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:655 (function). */
public final class load_old_dt_cumAdt implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_old_dt_cumAdt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:655 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_old_dt_cumAdt();
}
