package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:60 (function). */
public final class gdc_launch_dependents implements ai.flashinfer.NativeMappable {
    private final long address;
    public gdc_launch_dependents(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:60 */
    public static native void mamba_kernel_checkpointing_ssu_common_gdc_launch_dependents();
}
