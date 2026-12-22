package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:86 (function). */
public final class load_phase1_coeffs implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_phase1_coeffs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:86 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_load_phase1_coeffs();
}
