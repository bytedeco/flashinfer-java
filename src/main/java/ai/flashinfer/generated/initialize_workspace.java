package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:437 (function). */
public final class initialize_workspace implements ai.flashinfer.NativeMappable {
    private final long address;
    public initialize_workspace(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:437 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_initialize_workspace();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:73 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_initialize_workspace();
}
