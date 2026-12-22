package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:815 (function). */
public final class compute_output_and_store implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_output_and_store(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:815 */
    public static native void mamba_kernel_checkpointing_ssu_main_compute_output_and_store();
}
