package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:111 (function). */
public final class state_byte_of implements ai.flashinfer.NativeMappable {
    private final long address;
    public state_byte_of(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:111 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_state_byte_of();
}
