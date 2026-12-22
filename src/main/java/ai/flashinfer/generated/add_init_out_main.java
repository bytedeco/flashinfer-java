package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:281 (function). */
public final class add_init_out_main implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_init_out_main(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:281 */
    public static native void mamba_kernel_checkpointing_ssu_main_add_init_out_main();
}
