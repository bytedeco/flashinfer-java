package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:55 (function). */
public final class gdc_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public gdc_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:55 */
    public static native void mamba_kernel_checkpointing_ssu_common_gdc_wait();
}
