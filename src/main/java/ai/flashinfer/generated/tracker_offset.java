package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:72 (function). */
public final class tracker_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public tracker_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:72 */
    public static native void mamba_kernel_checkpointing_ssu_common_tracker_offset();
}
