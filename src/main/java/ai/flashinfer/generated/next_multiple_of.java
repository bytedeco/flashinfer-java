package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:77 (function). */
public final class next_multiple_of implements ai.flashinfer.NativeMappable {
    private final long address;
    public next_multiple_of(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:77 */
    public static native void mamba_kernel_checkpointing_ssu_common_next_multiple_of();
}
