package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:259 (function). */
public final class replay_state_mma_8bit_chain implements ai.flashinfer.NativeMappable {
    private final long address;
    public replay_state_mma_8bit_chain(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:259 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_replay_state_mma_8bit_chain();
}
