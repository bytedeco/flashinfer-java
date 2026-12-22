package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1519 (function). */
public final class softmax implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1519 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_softmax();
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:684 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_mainloop_tma_warpspecialized_softmax();
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:681 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_mainloop_warpspecialized_softmax();
}
