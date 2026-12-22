package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:529 (function). */
public final class pipeline_mma_s implements ai.flashinfer.NativeMappable {
    private final long address;
    public pipeline_mma_s(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:529 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_pipeline_mma_s();
}
