package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:1268 (function). */
public final class ssu_nocheckpoint implements ai.flashinfer.NativeMappable {
    private final long address;
    public ssu_nocheckpoint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:1268 */
    public static native void mamba_kernel_checkpointing_ssu_ssu_nocheckpoint();
}
