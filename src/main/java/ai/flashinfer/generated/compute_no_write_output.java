package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:734 (function). */
public final class compute_no_write_output implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_no_write_output(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:734 */
    public static native void mamba_kernel_checkpointing_ssu_compute_no_write_output();
}
