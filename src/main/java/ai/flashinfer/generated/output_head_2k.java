package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:312 (function). */
public final class output_head_2k implements ai.flashinfer.NativeMappable {
    private final long address;
    public output_head_2k(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:312 */
    public static native void mamba_kernel_checkpointing_ssu_main_output_head_2k();
}
