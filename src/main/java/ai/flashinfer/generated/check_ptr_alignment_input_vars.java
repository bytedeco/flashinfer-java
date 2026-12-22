package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:186 (function). */
public final class check_ptr_alignment_input_vars implements ai.flashinfer.NativeMappable {
    private final long address;
    public check_ptr_alignment_input_vars(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:186 */
    public static native void mamba_common_check_ptr_alignment_input_vars();
}
