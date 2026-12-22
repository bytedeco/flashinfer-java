package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:815 (function). */
public final class load_cpasync implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_cpasync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:815 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_load_cpasync();
}
