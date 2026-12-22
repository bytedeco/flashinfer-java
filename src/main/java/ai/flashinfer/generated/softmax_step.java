package ai.flashinfer.generated;

/** Generated from attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:487 (function). */
public final class softmax_step implements ai.flashinfer.NativeMappable {
    private final long address;
    public softmax_step(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:487 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_mainloop_tma_warpspecialized_softmax_step();
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:484 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_mainloop_warpspecialized_softmax_step();
}
