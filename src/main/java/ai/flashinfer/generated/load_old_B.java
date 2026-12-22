package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:72 (function). */
public final class load_old_B implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_old_B(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:72 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_load_old_B();
}
