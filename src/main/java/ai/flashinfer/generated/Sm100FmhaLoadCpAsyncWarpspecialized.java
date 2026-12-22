package ai.flashinfer.generated;

/** Generated from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:44 (class). */
public final class Sm100FmhaLoadCpAsyncWarpspecialized implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100FmhaLoadCpAsyncWarpspecialized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp. */
    public native long dQ();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp. */
    public native long dNewK();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp. */
    public native long dNewV();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp. */
    public native long dCacheK();
    /** Mapped field from attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp. */
    public native long dCacheV();
}
