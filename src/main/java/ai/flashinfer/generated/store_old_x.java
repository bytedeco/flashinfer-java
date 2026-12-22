package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:2022 (function). */
public final class store_old_x implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_old_x(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:2022 */
    public static native void mamba_kernel_checkpointing_ssu_common_store_old_x();
}
