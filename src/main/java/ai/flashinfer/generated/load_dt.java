package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:148 (function). */
public final class load_dt implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_dt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:148 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_load_dt();
}
