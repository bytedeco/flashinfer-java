package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:931 (function). */
public final class main_maxnreg implements ai.flashinfer.NativeMappable {
    private final long address;
    public main_maxnreg(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:931 */
    public static native void mamba_kernel_checkpointing_ssu_main_main_maxnreg();
}
