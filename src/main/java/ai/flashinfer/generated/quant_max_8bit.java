package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_8bit.cuh:141 (function). */
public final class quant_max_8bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public quant_max_8bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:141 */
    public static native void mamba_kernel_checkpointing_ssu_8bit_quant_max_8bit();
}
