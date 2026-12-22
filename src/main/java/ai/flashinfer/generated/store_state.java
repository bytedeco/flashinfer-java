package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1981 (function). */
public final class store_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1981 */
    public static native void mamba_kernel_checkpointing_ssu_common_store_state();
}
