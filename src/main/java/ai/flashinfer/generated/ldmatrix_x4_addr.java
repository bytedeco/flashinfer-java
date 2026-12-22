package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1582 (function). */
public final class ldmatrix_x4_addr implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix_x4_addr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1582 */
    public static native void mamba_kernel_checkpointing_ssu_common_ldmatrix_x4_addr();
}
