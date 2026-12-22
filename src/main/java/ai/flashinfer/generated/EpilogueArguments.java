package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:276 (class). */
public final class EpilogueArguments implements ai.flashinfer.NativeMappable {
    private final long address;
    public EpilogueArguments(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_o();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long stride_lse();
}
