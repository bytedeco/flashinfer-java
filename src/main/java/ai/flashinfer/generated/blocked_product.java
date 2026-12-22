package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:308 (function). */
public final class blocked_product implements ai.flashinfer.NativeMappable {
    private final long address;
    public blocked_product(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:308 */
    public static native void mamba_kernel_checkpointing_ssu_common_blocked_product();
}
