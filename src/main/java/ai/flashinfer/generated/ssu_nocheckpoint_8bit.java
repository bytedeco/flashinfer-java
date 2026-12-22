package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:1251 (function). */
public final class ssu_nocheckpoint_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public ssu_nocheckpoint_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1251 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_ssu_nocheckpoint_8bit();
}
