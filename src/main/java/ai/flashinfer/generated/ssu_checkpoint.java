package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:1229 (function). */
public final class ssu_checkpoint implements ai.flashinfer.NativeMappable {
    private final long address;
    public ssu_checkpoint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:1229 */
    public static native void mamba_kernel_checkpointing_ssu_ssu_checkpoint();
}
