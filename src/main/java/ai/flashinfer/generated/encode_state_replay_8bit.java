package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:567 (function). */
public final class encode_state_replay_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public encode_state_replay_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:567 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_encode_state_replay_8bit();
}
