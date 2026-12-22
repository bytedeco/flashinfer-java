package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1292 (function). */
public final class precompute_dB_coeff implements ai.flashinfer.NativeMappable {
    private final long address;
    public precompute_dB_coeff(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1292 */
    public static native void mamba_kernel_checkpointing_ssu_common_precompute_dB_coeff();
}
