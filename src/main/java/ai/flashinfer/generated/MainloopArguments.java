package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:251 (class). */
public final class MainloopArguments implements ai.flashinfer.NativeMappable {
    private final long address;
    public MainloopArguments(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long softmax_scale();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_q_latent();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_q_rope();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_c_latent();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_k_rope();
}
