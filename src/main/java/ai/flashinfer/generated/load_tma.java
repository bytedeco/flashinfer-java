package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1071 (function). */
public final class load_tma implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_tma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1071 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_load_tma();
}
