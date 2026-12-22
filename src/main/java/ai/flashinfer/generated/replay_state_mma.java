package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:278 (function). */
public final class replay_state_mma implements ai.flashinfer.NativeMappable {
    private final long address;
    public replay_state_mma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:278 */
    public static native void mamba_kernel_checkpointing_ssu_replay_state_mma();
}
