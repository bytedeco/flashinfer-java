package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:176 (function). */
public final class apply_variable_length implements ai.flashinfer.NativeMappable {
    private final long address;
    public apply_variable_length(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:176 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_apply_variable_length();
    /** attention/blackwell/collective/fmha_fusion.hpp:168 */
    public static native void attention_blackwell_collective_fmha_fusion_apply_variable_length();
    /** attention/blackwell/collective/fmha_fusion.hpp:179 */
    public static native void attention_blackwell_collective_fmha_fusion_apply_variable_length_2();
}
