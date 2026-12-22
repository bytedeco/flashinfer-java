package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1643 (function). */
public final class rescale implements ai.flashinfer.NativeMappable {
    private final long address;
    public rescale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1643 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_rescale();
}
