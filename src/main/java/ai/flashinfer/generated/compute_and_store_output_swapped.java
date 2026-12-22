package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:939 (function). */
public final class compute_and_store_output_swapped implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_and_store_output_swapped(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:939 */
    public static native void mamba_kernel_checkpointing_ssu_compute_and_store_output_swapped();
}
