package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:501 (function). */
public final class replay_state_mma_main implements ai.flashinfer.NativeMappable {
    private final long address;
    public replay_state_mma_main(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:501 */
    public static native void mamba_kernel_checkpointing_ssu_main_replay_state_mma_main();
}
