package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:151 (function). */
public final class pack_float2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public pack_float2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:151 */
    public static native void mamba_kernel_checkpointing_ssu_common_pack_float2();
}
