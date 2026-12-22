package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1403 (function). */
public final class make_state_b_s2r implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_state_b_s2r(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1403 */
    public static native void mamba_kernel_checkpointing_ssu_common_make_state_b_s2r();
}
