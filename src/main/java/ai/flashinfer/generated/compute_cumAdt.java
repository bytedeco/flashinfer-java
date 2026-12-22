package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:625 (function). */
public final class compute_cumAdt implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_cumAdt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:625 */
    public static native void mamba_kernel_checkpointing_ssu_common_compute_cumAdt();
}
