package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:193 (function). */
public final class stochastic_round_pair_with_philox_refresh implements ai.flashinfer.NativeMappable {
    private final long address;
    public stochastic_round_pair_with_philox_refresh(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:193 */
    public static native void mamba_kernel_checkpointing_ssu_stochastic_round_pair_with_philox_refresh();
}
