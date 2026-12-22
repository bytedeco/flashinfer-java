package ai.flashinfer.generated;

/** Generated from attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp:45 (class). */
public final class Sm100FmhaLoadTmaWarpspecialized implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100FmhaLoadTmaWarpspecialized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp. */
    public native long layout_Q();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp. */
    public native long layout_K();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp. */
    public native long layout_V();
}
