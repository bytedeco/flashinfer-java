package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:358 (function). */
public final class load_tile_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_tile_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:358 */
    public static native void mamba_kernel_checkpointing_ssu_common_load_tile_async();
}
