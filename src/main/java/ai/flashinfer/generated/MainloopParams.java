package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:301 (class). */
public final class MainloopParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public MainloopParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long tma_load_q_latent();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long tma_load_q_rope();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long tma_load_c_latent();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long tma_load_k_rope();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long tma_load_c_latent_transpose();
}
