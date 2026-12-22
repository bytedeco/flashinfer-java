package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:164 (function). */
public final class compute_cumAdt_pw implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_cumAdt_pw(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:164 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_compute_cumAdt_pw();
}
