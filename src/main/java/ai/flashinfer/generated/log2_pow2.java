package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:225 (function). */
public final class log2_pow2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public log2_pow2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:225 */
    public static native void mamba_kernel_checkpointing_ssu_common_log2_pow2();
}
